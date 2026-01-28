package com.web.servlet;

import com.domain.Product;
import com.domain.ResultInfo;
import com.domain.User;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.service.impl.ProductServiceImpl;

import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/addcartServlet")
public class AddcartServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String name = request.getParameter("product_name");
        int number = Integer.parseInt(request.getParameter("number"));
        User user =(User)request.getSession().getAttribute("user");

        Product product = new ProductServiceImpl().findProductByname(name);
        int i = new ProductServiceImpl().addcart(product,user.getId(),number);

        //响应
        ResultInfo info = new ResultInfo();
        if (i<0){
            info.setFlag(false);
            info.setErrorMsg("该商品已经在购物车里啦！");
            ObjectMapper mapper = new ObjectMapper();
            response.setContentType("application/json;charset=utf-8");
            mapper.writeValue(response.getOutputStream(),info);
            return;
        }
        if (i==1){
            info.setFlag(true);
        }else {
            info.setFlag(false);
            info.setErrorMsg("商品添加异常！");
        }
        ObjectMapper mapper = new ObjectMapper();
        response.setContentType("application/json;charset=utf-8");
        mapper.writeValue(response.getOutputStream(),info);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        this.doGet(request, response);
    }
}