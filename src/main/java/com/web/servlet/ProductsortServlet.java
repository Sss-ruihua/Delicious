package com.web.servlet;

import com.domain.Address;
import com.domain.Product;
import net.sf.json.JSONArray;

import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/productsortServlet")
public class ProductsortServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String choose = request.getParameter("choose");
        List<Product> list =(List)request.getSession().getAttribute("list");
        if (choose.equals("1")){
            //价格从高到低
            if (list.size()>=2){
                for (int i=0;i<list.size();i++){
                    for (int j = 0; j < list.size()-i-1; j++) {
                        if (list.get(j).getProduct_value()<list.get(j+1).getProduct_value()){
                            Product temp = new Product();
                            copy(temp,list.get(j+1));
                            list.set(j+1,list.get(j));
                            list.set(j,temp);
                        }
                    }
                }
            }
        }else if (choose.equals("2")){
            //价格从低到高
            if (list.size()>=2){
                for (int i=0;i<list.size();i++){
                    for (int j = 0; j < list.size()-i-1; j++) {
                        if (list.get(j).getProduct_value()>list.get(j+1).getProduct_value()){
                            Product temp = new Product();
                            copy(temp,list.get(j));
                            list.set(j,list.get(j+1));
                            list.set(j+1,temp);
                        }
                    }
                }
            }
        }
        request.getSession().setAttribute("list",list);
        //转化为json对象发回前端
        JSONArray json = JSONArray.fromObject(list);
        //使用方法变化字符串
        String result = json.toString();
        //设置响应数据格式
        response.setContentType("application/json;charset=utf-8");
        //将json数据写回前台
        response.getWriter().write(result);
    }
    Product copy(Product temp,Product now){
        temp.setPid(now.getPid());
        temp.setProduct_name(now.getProduct_name());
        temp.setProduct_value(now.getProduct_value());
        temp.setDescription(now.getDescription());
        temp.setMain_img(now.getMain_img());
        temp.setMinor_img(now.getMinor_img());
        temp.setText(now.getText());
        return temp;
    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        this.doGet(request, response);
    }
}