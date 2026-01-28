package com.dao;

import com.domain.Address;

import java.util.List;

public interface AddressDao {
    /*
     * 保存收获地址
     * 形参： Address address
     * 返回值：
     * */
    void save (Address address);
    /*
     * 根据id查找地址
     * 形参： int id
     * 返回值：Address 对象
     * */
    List<Address> finAddressByid(int id);
    /*
     * 根据id修改地址
     * 形参： Address address,int add_user
     * 返回值：影响的行数
     * */
    int upaddressByaid(Address address,int aid);
    /*
     * 根据aid删除地址
     * 形参： int aid
     * 返回值：影响的行数
     * */
    int deAddressByaid(int aid);
    /*
     * 把aid的设为默认地址
     * 形参： int aid , int userid
     * 返回值：影响的行数
     * */
    int SetdefaultByaid(int aid,int userid);
}
