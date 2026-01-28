package com.dao;

import com.domain.Product;
import com.domain.Productshow;

import java.util.List;

public interface ProductDao {
    /*根据商品名称查询商品
     * 形参： String name
     * 返回值：Product对象
     * */
     Product findproductByname(String name);
    /*添加商品到购物车
     * 形参：Product product , int userid
     * 返回值：int
     * */
    int addcart(Product product,int userid,int number);
    /*跟据用户id查询购物车内容
     * 形参：int id
     * 返回值：商品展示类集合
     * */
    List<Productshow> findcartByid(int id);
    /*跟据商品id查询购买数量
     * 形参：String cid
     * 返回值：购买数量
     * */
    int findnumberbycid(String cid);
    /*跟据商品id查询保存新的number
     * 形参：String cid, int number
     * 返回值：受影响的行数
     * */
    int savenumberBycid(String cid, int number);
    /*跟据商品cid删除购物车内商品
     * 形参：int cid
     * 返回值：受影响的行数
     * */
    int deProductBycid(int cid);
    /*根据用户id删除购物车内全部商品
     * 形参：int userid
     * 返回值：受影响的行数
     * */
    int deProductAllByuserid(int userid);
    /*根据用户id和商品名查询购物车中是否存在
     * 形参：String productName, int userid
     * 返回值：查询出的行数
     * */
    int findProductBynameanduserid(String productName, int userid);
    /*根据用户id和商品名查询购物车商品
     * 形参：String productName, int userid
     * 返回值：Productshow对象
     * */
    Productshow findcartBynameAnduserid(String name, int userid);
}
