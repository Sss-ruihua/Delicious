package com.service.impl;

import com.dao.UserDao;
import com.dao.impl.AddressDaoImpl;
import com.dao.impl.ProductDaoImpl;
import com.dao.impl.UserDaoImpl;
import com.domain.Address;
import com.domain.Product;
import com.domain.Score;
import com.domain.User;
import com.service.UserService;
import com.util.MailUtils;

import java.util.List;

public class UserServiceImpl implements UserService {
    private UserDao userDao = new UserDaoImpl();
    /*
     * 注册用户
     * 形参： user
     * 返回值：
     * */
    @Override
    public boolean regist(User user) {
//1，根据用户名查询
        User u = userDao.findByUsername(user.getUsername());
//2.判断
        if (u!=null){
        //用户名存在，注册失败
            return false;
        }
        //用户名不存在，保存用户信息
        userDao.save(user);
        return true;


    }
    /*
     * 用户登录
     * 形参： user
     * 返回值：user对象
     * */
    @Override
    public User login(User user) {
        return userDao.findByUsernameAndPassword(user.getUsername(),user.getPassword());
    }
    /*
     * 检测用户名重复
     * 形参： String username
     * 返回值：user对象
     * */
    @Override
    public User checkUsername(String username) {
        return userDao.findByUsername(username);
    }
    /*
     * 修改用户信息
     * 形参： User user ， String username
     * 返回值：受影响的行数
     * */
    @Override
    public int laterUser(User user ,String oldname) {
        return userDao.laterUserByUsername(user,oldname);
    }

    @Override
    public int updateimg(User user) {
        return userDao.updateimgUsername(user);
    }

    /*
     * 保存用户评论
     * 形参：Score score
     * 返回值：受影响的行数
     * */
    @Override
    public int scoremethod(Score score) {
        return userDao.save_score(score);
    }

    @Override
    public boolean sendEmail(String username) {
        User user = new User();
        user = new UserDaoImpl().findByUsername(username);
        MailUtils.sendMail(user.getEmail(),"<a href=http://localhost/newproject/forgetthree.html?uid="+user.getUuid()+">"+"【点击修改密码】"+"</a>","修改密码");
        int i = new UserDaoImpl().setflagtoone(username);
        if (i == 1){
            return true;
        }else{
            return false;
        }
    }

    @Override
    public int UserFlagByUuid(String Uuid) {
        return userDao.findUserFlagByUuid(Uuid);
    }

    @Override
    public int deleteAddress(String userid, String id) {
        //根据用户id查询地址list
        List<Address> list = new AddressDaoImpl().finAddressByid(Integer.parseInt(userid));
        //默认地址检查
        String defaultAddress = list.get(Integer.parseInt(id)).getDefault_address();
        if (defaultAddress.equals("1")){
            return -1;
        }
        //获取第id条的aid
        int aid = list.get(Integer.parseInt(id)).getAid();
        //调用Dao删除
        return new AddressDaoImpl().deAddressByaid(aid);
    }

    @Override
    public List findproduct(String find) {
        //查找商品
        List<Product> list = new ProductDaoImpl().findproductBykeyword(find);
        return list;
    }

    @Override
    public int upaddressByindexAndid(String index,int userid,Address address) {
        //获取用户的地址列表
        List<Address> addresses = new AddressDaoImpl().finAddressByid(userid);

        return new AddressDaoImpl().upaddressByaid(address,addresses.get(Integer.parseInt(index)).getAid());

    }

    @Override
    public void save(Address address, int userid) {
        AddressDaoImpl impl = new AddressDaoImpl();
        List<Address> list = impl.finAddressByid(userid);
        if (list.isEmpty()){
            address.setDefault_address("1");
        }else {
            address.setDefault_address("0");
        }
        impl.save(address);
    }

    @Override
    public int SetdefaultByindex(String index, int id) {
        AddressDaoImpl addressDao = new AddressDaoImpl();
        List<Address> list = addressDao.finAddressByid(id);
        int aid = list.get(Integer.parseInt(index)).getAid();

        return addressDao.SetdefaultByaid(aid,id);
    }
}
