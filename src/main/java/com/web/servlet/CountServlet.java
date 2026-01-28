package com.web.servlet;

import com.domain.Productshow;
import com.domain.ResultInfo;
import com.domain.User;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.service.impl.ProductServiceImpl;
import net.sf.json.JSONArray;

import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

@WebServlet("/countServlet")
public class CountServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String msg = request.getParameter("name");
        //切割商品名字符串
        String[] product_name_list = msg.split("&");
        User user = (User) request.getSession().getAttribute("user");

        List<Productshow> count = new ProductServiceImpl().count(product_name_list,user.getId());

        request.getSession().setAttribute("count",count);
        ResultInfo info = new ResultInfo();
        //把用户要购买的商品存入
        if (count.size()-1== product_name_list.length){
            //数据正常
/*            //转化为json对象发回前端
            JSONArray json = JSONArray.fromObject(count);
            //使用方法变化字符串
            String  result  =  json.toString();*/

            info.setFlag(true);

/*            //将json数据写回前台
            response.getWriter().write(result);*/
        }else {
            //数据异常
            /*ObjectMapper mapper = new ObjectMapper();
            response.setContentType("application/json;charset=utf-8");
            mapper.writeValue(response.getOutputStream(),null);*/
            info.setFlag(false);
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