package com.dao.impl;

import com.dao.AddressDao;
import com.domain.Address;
import com.util.JDBCUtils;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class AddressDaoImpl implements AddressDao {
    JdbcTemplate template = new JdbcTemplate(JDBCUtils.getDataSource());
    public void save(Address address) {
        //1.定义sql
        String sql = "insert into address (name,phone_number,address,postal_code,add_user,more_address,default_address) values(?,?,?,?,?,?,?)";
        //2.执行sql
        try {
            template.update(sql,address.getName(),address.getPhone_number(),address.getAddress(),address.getPostal_code(),
                                address.getAdd_user(),address.getMore_address(),address.getDefault_address());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Address> finAddressByid(int id) {
        Address address = null;
        //1.定义sql
        String sql = "select * from address where add_user = ?";
        List<Address> list = template.query(sql, new RowMapper<Address>() {
            @Override
            public Address mapRow(ResultSet rs, int i) throws SQLException {
                return new Address(rs.getInt("aid"), rs.getString("name"), rs.getString("phone_number"),
                        rs.getString("address"),rs.getString("postal_code"), rs.getInt("add_user"),
                        rs.getString("more_address"), rs.getString("default_address"));
            }
        },id);
                return list;
    }

    @Override
    public int upaddressByaid(Address address,int aid) {

        //1.定义sql
        String sql = "update address set name = ? , phone_number = ? , address = ?  , postal_code = ? , more_address = ?  where aid = ? ";
        //2.执行sql
        return template.update(sql,address.getName(),address.getPhone_number(),address.getAddress(),address.getPostal_code(),address.getMore_address(),aid);

    }

    @Override
    public int deAddressByaid(int aid) {
        //1.定义sql
        String sql = "delete from address where aid = ?";
        //2.执行sql
        return template.update(sql, aid);
    }

    @Override
    public int SetdefaultByaid(int aid,int userid) {
        //先全部设为0
        //1.定义sql
        String sql1 = "update address set default_address = ? where add_user = ? ";
        //2.执行sql
        template.update(sql1,"0",userid);

        //再设置默认地址
        //1.定义sql
        String sql2 = "update address set default_address = ?  where aid = ? ";
        //2.执行sql
        return template.update(sql2,"1",aid);
    }
}
