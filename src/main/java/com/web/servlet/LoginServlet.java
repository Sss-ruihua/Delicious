package com.web.servlet;

import com.domain.ResultInfo;
import com.domain.User;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.service.impl.UserServiceImpl;
import org.apache.commons.beanutils.BeanUtils;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

import java.util.Map;

@WebServlet("/loginServlet")
public class LoginServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        //1.获取用户提交的信息
        Map<String, String[]> map = request.getParameterMap();
        //2.封装用户对象
        User user = new User();
        try {
            BeanUtils.populate(user, map);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
        //3.调用service层
        UserServiceImpl service = new UserServiceImpl();
        User u = service.login(user);
        //4.判断
        ResultInfo info = new ResultInfo();
        if (u == null){
            //登录失败
            info.setFlag(false);
            info.setErrorMsg("用户名或密码错误！");
        }else {
            //登录成功
            u.setPassword("");
            request.getSession().setAttribute("user",u);
            info.setFlag(true);
        }
        //给前端响应信息
        ObjectMapper mapper = new ObjectMapper();

        response.setContentType("application/json;charset=utf-8");
        mapper.writeValue(response.getOutputStream(),info);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        this.doGet(request, response);
    }
}