package com.service.impl;

import com.dao.impl.ProductDaoImpl;
import com.domain.Product;
import com.domain.Productshow;
import com.service.ProductService;

import java.util.ArrayList;
import java.util.List;

public class ProductServiceImpl implements ProductService {
    @Override
    public  int decartnoe(int userid , int index) {
        //查询用户购物车内容
        List<Productshow> list = showcart(userid);

        Productshow productshow = list.get(index);

        return new ProductDaoImpl().deProductBycid(productshow.getCid());
    }

    @Override
    public List<Productshow> count(String[] list , int userid) {
        ProductDaoImpl productDao = new ProductDaoImpl();
        List<Productshow> Productshow_list = new ArrayList<>();
        int cot = 0;
        for (String name : list) {
            Productshow productshow = productDao.findcartBynameAnduserid(name,userid);
            Productshow_list.add(productshow);
            cot += productshow.getProduct_value()*productshow.getNumber();
        }
        //伪商品
        Productshow_list.add(new Productshow(0,"结算",cot,"",1,0));
        return Productshow_list;
    }

    @Override
    public int selectdelete(int id, String indexs) {
        ProductDaoImpl dao = new ProductDaoImpl();
        String[] split = indexs.split("-");
        int[] index = new int[split.length];
        for (int i = 0; i < split.length; i++) {
            index[i] = Integer.parseInt(split[i]);
        }
        int cid,cot=0;
        List<Productshow> list = dao.findcartByid(id);
        for (int i = 0; i < index.length; i++) {
            cid = list.get(index[i]).getCid();
            dao.deProductBycid(cid);
            cot++;
        }
        return cot;
    }

    @Override
    public Product findProductByname(String name) {
        return new ProductDaoImpl().findproductByname(name);
    }

    @Override
    public int addcart(Product product,int userid,int number) {
        //联表查询，是否已添加
        int i = new ProductDaoImpl().findProductBynameanduserid(product.getProduct_name(),userid);
        if (i==1){
            //没查出来
            return new ProductDaoImpl().addcart(product,userid,number);
        }
        return -1;
    }

    @Override
    public List<Productshow> showcart(int id) {
        return new ProductDaoImpl().findcartByid(id);
    }

    @Override
    public int changnumber(String choose, String cid ,int userid) {
        ProductDaoImpl productDao = new ProductDaoImpl();
        //查询此时商品的购买数量
        int number = productDao.findnumberbycid(cid);
        //判断
        if (choose.equals("sub")&&number>1){
            number -= 1;
        }else if (choose.equals("add")||number<5){
            number += 1;
        }
        //保存商品数量
        return productDao.savenumberBycid(cid,number);
    }
}
