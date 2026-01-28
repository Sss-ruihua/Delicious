package com.dao;

import com.domain.Score;
import com.domain.Scoreshow;
import com.domain.User;

import java.util.List;

public interface UserDao {
    /*
     *根据用户名查询用户
     * 形参： username
     * 返回值：用户对象
     * */
    User findByUsername(String username);
    /*
     *添加用户
     * 形参： user
     * 返回值：
     * */
    void save(User user);
    /*
     *根据用户名和密码查询用户
     * 形参： String username , String password
     * 返回值：用户对象
     * */
    User findByUsernameAndPassword(String username , String password);
    /*
     * 修改用户信息
     * 形参： User user ， String username
     * 返回值：受影响的行数
     * */
    int laterUserByUsername(User user, String oldname);

    int updateimgUsername(User user);

    int save_score(Score score);
    /*
     * 根据商品id查询评论信息
     * 形参： int id
     * 返回值：返回评论对象集合
     * */
    List<Scoreshow> findScoreNumberByid(int id);
    /*
     * 根据用户id查询User
     * 形参： int id
     * 返回值：User对象
     * */
    User findUserByid(int id);
    /*
     * 根据用户名修改状态码为1
     * 形参： String username
     * 返回值：受影响的行数
     * */
    int setflagtoone(String username);
    /*
     * 根据用户识别码修改密码
     * 形参： String Uuid, String password
     * 返回值：受影响的行数
     * */
    int laterPassword(String Uuid, String password);
    /*
     * 根据用户识别码查询状态码
     * 形参： String uuid
     * 返回值：用户状态码
     * */
    int findUserFlagByUuid(String uuid);
    /*
     * 根据用户名查询id
     * 形参： String username
     * 返回值：用户id
     * */
    int findUseridByusername(String username);
}
