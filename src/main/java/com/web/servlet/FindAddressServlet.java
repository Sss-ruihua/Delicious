package com.web.servlet;

import com.dao.impl.AddressDaoImpl;
import com.dao.impl.UserDaoImpl;
import com.domain.Address;
import com.domain.Scoreshow;
import com.domain.User;
import com.fasterxml.jackson.databind.ObjectMapper;
import net.sf.json.JSONArray;

import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/findAddressServlet")
public class FindAddressServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        //获取前台提交的用户id
        int id = Integer.parseInt(request.getParameter("id"));
        //根据用户id查询并封装
        List<Address> address = new AddressDaoImpl().finAddressByid(id);
        //转化为json对象发回前端
        JSONArray json = JSONArray.fromObject(address);
        //使用方法变化字符串
        String  result  =  json.toString();
        //设置响应数据格式
        response.setContentType("application/json;charset=utf-8");
        //将json数据写回前台
        response.getWriter().write(result);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        this.doGet(request, response);
    }
}