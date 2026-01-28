package com.web.servlet;

import com.dao.impl.AddressDaoImpl;
import com.dao.impl.UserDaoImpl;
import com.domain.Address;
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

@WebServlet("/saveAddressServlet")
public class SaveAddressServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        //获取提交的数据封装对象
        Address address = new Address();
        address.setName(request.getParameter("name"));
        address.setPhone_number(request.getParameter("phone_number"));
        //拼接地址
        address.setAddress(request.getParameter("cmbProvince") +" "+ request.getParameter("cmbCity") +
                            request.getParameter("cmbArea") +" " );
        address.setMore_address(request.getParameter("more_address"));
        address.setPostal_code(request.getParameter("postal_code"));
        address.setAdd_user(new UserDaoImpl().findUseridByusername(request.getParameter("username")));

        User user = (User) request.getSession().getAttribute("user");
        //调用service
        new UserServiceImpl().save(address,user.getId());

        //响应
        ResultInfo info = new ResultInfo();
        info.setFlag(true);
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