package com.web.servlet;

import com.domain.Product;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/flipServlet")
public class FlipServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String choose = request.getParameter("choose");
        int currentPage =(Integer)request.getSession().getAttribute("currentPage");//当前页数
        int pageSize =Integer.parseInt(request.getParameter("pageSize"));//获取前台提交的每页的数量
        List<Product> list = (List)request.getSession().getAttribute("list");//商品集合
        int totalPage = list.size()%pageSize==0? list.size()/ pageSize:list.size()/pageSize+1;//计算总页数
        if (choose.equals("add")){
            //向前翻页
            if (currentPage<totalPage){
                currentPage+=1;
            }
        }
        if (choose.equals("depress")){
            //向前翻页
            if (currentPage>1){
                currentPage-=1;
            }
        }
        //将info对象序列化为json
        ObjectMapper mapper = new ObjectMapper();
        String json = mapper.writeValueAsString(currentPage);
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