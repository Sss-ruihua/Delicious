package com.dao.impl;

import com.dao.UserDao;
import com.domain.Score;
import com.domain.Scoreshow;
import com.domain.User;
import com.util.JDBCUtils;
import com.util.Md5Util;
import com.util.UuidUtil;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class UserDaoImpl implements UserDao {
    private JdbcTemplate template = new JdbcTemplate(JDBCUtils.getDataSource());

    @Override
    public User findByUsername(String username) {
        User user = null;
        try {
//1.定义sql
            String sql = "select * from user where username = ?";
//2.执行sql
            user = template.queryForObject(sql, new BeanPropertyRowMapper<User>(User.class), username);
        } catch (Exception e) {

        }

        return user;
    }

    @Override
    public void save(User user) {
        //1.定义sql
        String sql = "insert into user (username,password,email,Uuid) values(?,?,?,?)";
        //1.5 MD5加密
        try {
            String password = Md5Util.encodeByMd5(user.getPassword());
            //2.执行sql
            template.update(sql, user.getUsername(), password, user.getEmail(), UuidUtil.getUuid());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public User findByUsernameAndPassword(String username, String password) {
        User user = null;
        try {
//1.定义sql
            String sql = "select * from user where username = ? and password = ?";
            String p = Md5Util.encodeByMd5(password);
//2.执行sql
            user = template.queryForObject(sql, new BeanPropertyRowMapper<User>(User.class), username, p);
        } catch (Exception e) {

        }
        return user;
    }

    @Override
    public int laterUserByUsername(User user, String oldname) {
        //1.定义sql
        String sql = "update user set username = ?, birthday = ? , gender = ? where username = ? ";
        //2.执行sql
        return template.update(sql, user.getUsername(), user.getBirthday(), user.getGender(), oldname);
    }

    @Override
    public int updateimgUsername(User user) {
        //1.定义sql
        String sql = "update user set imagepath = ? where username = ? ";
        //2.执行sql
        return template.update(sql, user.getImagepath(), user.getUsername());
    }

    @Override
    public int save_score(Score score) {
        //1.定义sql
        String sql = "insert into main_comment (content,product_id,user_id,parent_comment_id,score,main_time) values(?,?,?,?,?,?)";
        //2.执行sql
        return template.update(sql, score.getContent(), score.getProduct_id(), score.getUserid(), 0, score.getScore(), score.getMain_time());
    }

    @Override
    public List<Scoreshow> findScoreNumberByid(int id) {
        //1.定义sql
        String sql = "SELECT * FROM main_comment WHERE product_id=? ";
        //2.执行sql
        List<Scoreshow> list = template.query(sql, new RowMapper<Scoreshow>() {
            @Override
            public Scoreshow mapRow(ResultSet rs, int i) throws SQLException {
                return new Scoreshow(rs.getInt("mid"), rs.getString("content"), rs.getInt("product_id"),
                        rs.getInt("user_id"), rs.getInt("parent_comment_id"), rs.getInt("score"),
                        rs.getString("main_time"), null, null);
            }
        }, id);
        return list;
    }

    @Override
    public User findUserByid(int id) {
        User user = null;
        try {
           //1.定义sql
            String sql = "select * from user where id = ?";
           //2.执行sql
            user = template.queryForObject(sql, new BeanPropertyRowMapper<User>(User.class), id);
        } catch (Exception e) {

        }
        return user;
    }

    @Override
    public int setflagtoone(String username) {
        //1.定义sql
        String sql = "update user set flag = ? where username = ? ";
        //2.执行sql
        return template.update(sql,1,username);
    }

    @Override
    public int laterPassword(String Uuid, String password)  {
        //1.定义sql
        String sql = "update user set flag = ? , password = ?  where Uuid = ? ";
        //1.5MD5加密
        try {
            password = Md5Util.encodeByMd5(password);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        //2.执行sql
        return template.update(sql,0,password,Uuid);
    }

    @Override
    public int findUserFlagByUuid(String Uuid) {
        User user = new User();
        //1.定义sql
        String sql = "SELECT * FROM user WHERE Uuid=? ";
        //2.执行sql
        user = template.queryForObject(sql, new BeanPropertyRowMapper<User>(User.class),Uuid);
        return Integer.parseInt(user.getFlag());
    }

    @Override
    public int findUseridByusername(String username) {
        User user = null;
        try {
//1.定义sql
            String sql = "select * from user where username = ?";
//2.执行sql
            user = template.queryForObject(sql, new BeanPropertyRowMapper<User>(User.class),username);
        } catch (Exception e) {

        }
            return user.getId();
    }
}
