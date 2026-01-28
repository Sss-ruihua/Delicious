package com.web.servlet;

import com.domain.PageBean;
import com.domain.Product;
import com.fasterxml.jackson.databind.ObjectMapper;
import net.sf.json.JSONArray;

import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/pageQueryServlet")
public class PageQueryServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        //获取前台提交的页码
        int currentPage =Integer.parseInt(request.getParameter("currentPage")) ;//当前页码（前台提交）
        request.getSession().setAttribute("currentPage",currentPage);//把当前页存入session域中
        int pageSize =Integer.parseInt(request.getParameter("pageSize")) ;//每页显示的条数（前台提交）
        //获取域中的商品集合
        List<Product> list = (List)request.getSession().getAttribute("list");
        PageBean pageBean = new PageBean();
        pageBean.setTotalCount(list.size());
        int totalPage = list.size()%pageSize==0? list.size()/ pageSize:list.size()/pageSize+1;
        pageBean.setTotalPage(totalPage);
        int start = (currentPage-1)*pageSize;
        int stop = start+pageSize;
        List<Product> templist = new ArrayList<>();

        if (stop<list.size()){
            for (int i = start;i<stop;i++){
                templist.add(list.get(i));
            }
        }else {
            for (int i = start;i<list.size();i++){
                templist.add(list.get(i));
            }
        }
        //转化为json对象发回前端
        JSONArray json = JSONArray.fromObject(templist);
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