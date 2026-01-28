package com.web.servlet;

import com.service.impl.UserServiceImpl;
import net.sf.json.JSONArray;

import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/findproductServlet")
public class FindproductServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        //获取前台提交的关键词
        String find = request.getParameter("find");
        //调用service
        List products = new UserServiceImpl().findproduct(find);
        request.getSession().setAttribute("list",products);
        //转化为json对象发回前端
        JSONArray json = JSONArray.fromObject(products);
        //使用方法变化字符串
        String result = json.toString();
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