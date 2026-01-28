package com.web.servlet;

import com.domain.ResultInfo;
import com.domain.User;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.service.impl.UserServiceImpl;

import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/CheckUsernameServlet")
public class CheckUsernameServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        User user ;
//1.获取前台提交的用户名
        String username = request.getParameter("username");
//2.调用service层
        UserServiceImpl userService = new UserServiceImpl();
        user = userService.checkUsername(username);
//3.判断
        ResultInfo info = new ResultInfo();
        if (user==null){
            //用户名可用
            info.setFlag(true);
        }else {
            //用户名不可用
            info.setFlag(false);
            info.setErrorMsg("用户名重复");
        }
//将info对象序列化为json
        ObjectMapper mapper = new ObjectMapper();
        String json = mapper.writeValueAsString(info);
//设置响应数据格式
        response.setContentType("application/json;charset=utf-8");
//将json数据写回前台
        response.getWriter().write(json);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        this.doGet(request, response);
    }
}