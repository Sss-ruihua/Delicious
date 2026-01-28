package com.web.servlet;

import com.domain.ResultInfo;
import com.domain.User;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.service.impl.UserServiceImpl;
import org.springframework.jdbc.core.RowMapper;

import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/deAddressServlet")
public class DeAddressServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        //前台提交的数据，删除的id
        String id = request.getParameter("id");
        //用户id
        User user = (User)request.getSession().getAttribute("user");
        int userid = user.getId();
        //调用service
        int i = new UserServiceImpl().deleteAddress(String.valueOf(userid), id);
        //响应
        ResultInfo info = new ResultInfo();
        if (i==-1){
            info.setFlag(false);
            info.setErrorMsg("默认地址不可删除！");
            ObjectMapper mapper = new ObjectMapper();

            response.setContentType("application/json;charset=utf-8");
            mapper.writeValue(response.getOutputStream(), info);
            return;
        }
        if (i==1){
            info.setFlag(true);
        }else {
            info.setFlag(false);
            info.setErrorMsg("地址删除异常");
        }
        ObjectMapper mapper = new ObjectMapper();

        response.setContentType("application/json;charset=utf-8");
        mapper.writeValue(response.getOutputStream(), info);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        this.doGet(request, response);
    }
}