package com.service;

import com.domain.Product;
import com.domain.Productshow;

import java.util.List;

public interface ProductService {
/*根据商品名称查询商品
 * 形参：String decode
 * 返回值：Product
* */
    Product findProductByname(String decode);
    /*添加商品到购物车
     * 形参：Product product  int userid
     * 返回值：int
     * */
    int addcart(Product product ,int useid,int number);
    /*跟据用户id查询购物车内容
     * 形参：int id
     * 返回值：商品展示类集合
     * */
    List<Productshow> showcart(int id);
    /*根据商品id和用户选择更改商品数量
     * 形参：String choose, String cid ,int userid
     * 返回值：影响的行数
     * */
    int changnumber(String choose, String cid,int userid);
    /*根据展示的购物车索引删除购物车内容
     * 形参：int index
     * 返回值：影响的行数
     * */
    int decartnoe(int userid ,int index);
    /*创建订单，计算总价
     * 形参：String[] productNameList
     * 返回值：商品集合
     * */
    List<Productshow> count(String[] productNameList ,int userid);
    /*根据展示的购物车索引字符串和用户id删除购物车内容
     * 形参：int id, String indexs
     * 返回值：影响的行数
     * */
    int selectdelete(int id, String indexs);
}
