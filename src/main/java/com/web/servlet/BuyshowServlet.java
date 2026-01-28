package com.web.servlet;

import com.dao.impl.ProductDaoImpl;
import com.domain.Productshow;
import com.domain.User;
import net.sf.json.JSONArray;

import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/buyshowServlet")
public class BuyshowServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        List<Productshow> list = (List<Productshow>) request.getSession().getAttribute("count");

        //转化为json对象发回前端
        JSONArray json = JSONArray.fromObject(list);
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