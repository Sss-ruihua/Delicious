package com.web.servlet;

import com.domain.ResultInfo;
import com.domain.User;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.service.UserService;
import com.service.impl.UserServiceImpl;

import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/setdefaultServlet")
public class SetdefaultServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        //要设为默认的地址索引
        String index = request.getParameter("id");
        User user = (User) request.getSession().getAttribute("user");

        int i = new UserServiceImpl().SetdefaultByindex(index,user.getId());

        //响应
        ResultInfo info = new ResultInfo();
        if (i==1){
            info.setFlag(true);
        }else {
            info.setFlag(false);
            info.setErrorMsg("数据异常！");
        }
        ObjectMapper mapper = new ObjectMapper();
        String json = mapper.writeValueAsString(info);
        response.setContentType("application/json;charset=utf-8");
        response.getWriter().write(json);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        this.doGet(request, response);
    }
}