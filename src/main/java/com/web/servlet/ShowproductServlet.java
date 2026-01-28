package com.web.servlet;

import com.domain.Product;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.service.ProductService;
import com.service.impl.ProductServiceImpl;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLDecoder;

@WebServlet("/showproductServlet")
public class ShowproductServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String product_url = request.getHeader("Referer");
        String s = product_url.split("=")[1];
        //url解码
        String name = URLDecoder.decode(s, "UTF-8");

        //调用service查询对象
        Product product = new ProductServiceImpl().findProductByname(name);

        //响应
        ObjectMapper mapper = new ObjectMapper();
        response.setContentType("application/json;charset=utf-8");
        mapper.writeValue(response.getOutputStream(),product);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        this.doGet(request, response);
    }
}