package com.web.servlet;

import com.dao.UserDao;
import com.dao.impl.UserDaoImpl;
import com.domain.ResultInfo;
import com.domain.User;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.service.impl.UserServiceImpl;
import org.apache.commons.beanutils.BeanUtils;

import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Calendar;
import java.util.Date;
import java.util.Map;

@WebServlet("/laterUserServlet")
public class LaterUserServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
//1.获取前台提交的数据，包括用户名，生日，性别，旧名字
        Map<String, String[]> map = request.getParameterMap();
        String oldUsername = request.getParameter("old_username");
//2.封装对象
        User user = new User();
        try {
            BeanUtils.populate(user, map);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (InvocationTargetException e) {
            throw new RuntimeException(e);
        }
//2.1检查生日是否合理
        if (!checkbirthday(user.getBirthday())){
            //不合理
            ResultInfo info = new ResultInfo();
            info.setFlag(false);
            info.setErrorMsg("生日不合法");
            ObjectMapper mapper = new ObjectMapper();

            response.setContentType("application/json;charset=utf-8");
            mapper.writeValue(response.getOutputStream(), info);
            return;
        }

//3.调用service完成注册
        UserServiceImpl service = new UserServiceImpl();
        int i = service.laterUser(user, oldUsername);
//4.设置响应
        ResultInfo info = new ResultInfo();
        User u = new UserDaoImpl().findByUsername(user.getUsername());
        if (i == 1) {
            //修改成功
            info.setFlag(true);
            u.setPassword("");
            request.getSession().setAttribute("user", u);
        } else {
            //修改异常
            info.setFlag(false);
            info.setErrorMsg("修改出现异常");
        }
        ObjectMapper mapper = new ObjectMapper();

        response.setContentType("application/json;charset=utf-8");
        mapper.writeValue(response.getOutputStream(), info);
    }
public boolean checkbirthday(String s){
    Calendar c = Calendar.getInstance();
    int nowyear = c.get(Calendar.YEAR);
    int nowmonth = c.get(Calendar.MONTH)+1;
    int nowday = c.get(Calendar.DAY_OF_MONTH);
    String[] split = s.split("-");
    int year = Integer.parseInt(split[0]);
    int month = Integer.parseInt(split[1]);
    int day = Integer.parseInt(split[2]);
    if (year==2024){
        return month >= 1 && month <= nowmonth && day >= 1 && day <= nowday;
    }else {
        return year > 1900 && year <= nowyear && month >= 1 && month <= 12 && day >= 1 && day <= 31;
    }
}
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        this.doGet(request, response);
    }
}