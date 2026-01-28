package com.dao.impl;

import com.dao.ProductDao;
import com.domain.*;
import com.fasterxml.jackson.databind.util.BeanUtil;
import com.util.JDBCUtils;
import com.util.Md5Util;
import com.util.UuidUtil;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class ProductDaoImpl implements ProductDao {
    JdbcTemplate template = new JdbcTemplate(JDBCUtils.getDataSource());
    public List<Product> findproductBykeyword(String find) {
        //定义sql
        String sql = "select * from product where product_name like '%" + find + "%' ";
        //2.执行sql
        List<Product> list = template.query(sql, new RowMapper<Product>() {
            @Override
            public Product mapRow(ResultSet rs, int i) throws SQLException {
                return new Product(rs.getInt("pid"), rs.getString("product_name"),
                        rs.getInt("product_value"),rs.getString("description"),rs.getString("main_img"),
                        rs.getString("minor_img"), rs.getString("text"));
            }
        });
        return list;
    }

    public Product findproductByname(String name) {
        Product product = null;
        try {
//1.定义sql
            String sql = "select * from product where product_name = ?";
//2.执行sql
            product = template.queryForObject(sql, new BeanPropertyRowMapper<Product>(Product.class), name);
        } catch (Exception e) {

        }
        return product;
    }

    public int addcart(Product product ,int userid ,int number) {
        //1.定义sql
        String sql = "insert into cart (product_name,product_value,number,userid) values(?,?,?,?)";
        try {
            //2.执行sql
            return template.update(sql, product.getProduct_name(), product.getProduct_value(),number, userid);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Productshow> findcartByid(int id) {
        Productshow productshow = null;
        //1.定义sql
        String sql = "select * from cart where userid = ?";
        //2.执行sql
        List<Productshow> list = template.query(sql, new RowMapper<Productshow>() {
            @Override
            public Productshow mapRow(ResultSet rs, int i) throws SQLException {
                return new Productshow(rs.getInt("cid"), rs.getString("product_name"), rs.getInt("product_value"),
                        rs.getString("kind"),rs.getInt("number"), rs.getInt("userid"));
            }
        },id);
        return list;
    }

    @Override
    public int findnumberbycid(String cid) {
        //1.定义sql
        String sql = "select * from cart where cid = ?";
        int id = Integer.parseInt(cid);
        //2.执行sql
        Productshow productshow = template.queryForObject(sql,new BeanPropertyRowMapper<Productshow>(Productshow.class),id);
        return productshow.getNumber();
    }

    @Override
    public int savenumberBycid(String cid, int number) {
        //1.定义sql
        String sql = "update cart set number = ? where cid = ? ";
        //2.执行sql
        return template.update(sql, number , Integer.parseInt(cid));
    }

    @Override
    public int deProductBycid(int cid) {
        //1.定义sql
        String sql = "delete from cart where cid = ?";
        //2.执行sql
        return template.update(sql, cid);
    }

    @Override
    public int deProductAllByuserid(int userid) {
        //1.定义sql
        String sql = "delete from cart where userid = ?";
        //2.执行sql
        return template.update(sql, userid);
    }

    @Override
    public int findProductBynameanduserid(String name, int userid) {
/*        Productshow productshow = null;
        //1.定义sql
        String sql = "select * form cart where product_name = ? , userid = ?";
        //2.执行sql
        productshow = template.queryForObject(sql,Productshow.class,productName,userid);
        if (productshow==null){
            return 0;
        }
        return 1;*/
        Productshow productshow = null;
        try {
//1.定义sql
            String sql = "select * from cart where product_name = ? and userid = ?";
//2.执行sql
            productshow = template.queryForObject(sql, new BeanPropertyRowMapper<Productshow>(Productshow.class),name,userid);
        } catch (Exception e) {

        }
        if (productshow==null){
            return 1;
        }
        return 0;
    }

    @Override
    public Productshow findcartBynameAnduserid(String name, int userid) {
        Productshow productshow = null;
        try {
//1.定义sql
            String sql = "select * from cart where product_name = ? and userid = ?";
//2.执行sql
            productshow = template.queryForObject(sql, new BeanPropertyRowMapper<Productshow>(Productshow.class),name,userid);
        } catch (Exception e) {

        }
        return productshow ;
    }
}
