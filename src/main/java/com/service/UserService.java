package com.service;

import com.domain.Address;
import com.domain.Score;
import com.domain.User;

import java.util.List;

public interface UserService {
    /*
     * 注册用户
     * 形参： user
     * 返回值：
     * */
    boolean regist(User user) ;
    /*
     * 用户登录
     * 形参： user
     * 返回值：user对象
     * */
    User login(User user);
    /*
     * 检测用户名重复
     * 形参： String username
     * 返回值：user对象
     * */
    User checkUsername(String username);
    /*
     * 修改用户信息
     * 形参： User user ， String username
     * 返回值：受影响的行数
     * */
    int laterUser(User user , String oldname);
    /*
     * 更新用户信息
     * 形参： User user ， String username
     * 返回值：受影响的行数
     * */
    int updateimg(User user);
    /*
     * 保存用户评论
     * 形参：Score score
     * 返回值：受影响的行数
     * */
    int scoremethod(Score score);
    /*
     * 发送修改密码的邮件，并修改用户状态码 0：正常   1：等待修改密码
     * 形参：String username
     * 返回值：操作是否成功
     * */
    boolean sendEmail(String username);
//
    int UserFlagByUuid(String Uuid);
    /*
     * 根据用户id，查询他保存的地址，获取第id条的aid，根据aid删除地址
     * 形参：String userid, String id
     * 返回值：
     * */
    int deleteAddress(String userid, String id);
    /*
     * 根据用户提交的关键词，查询相关的商品，获取商品list，返回前台展示
     * 形参：String find
     * 返回值：list
     * */
    List findproduct(String find);
    /*
     * 根据索引，修改单个地址
     * 形参：String index, int userid, Address address
     * 返回值：受影响的行数
     * */
    int upaddressByindexAndid(String index, int userid, Address address);
    /*
     * 保存用户地址
     * 形参：Address address,int userid
     * 返回值：
     * */
    void save(Address address,int userid);
    /*
     * 修改默认地址
     * 形参：String index, int id
     * 返回值：影响的行数
     * */
    int SetdefaultByindex(String index, int id);
}
