package com.web.servlet;

import com.dao.impl.UserDaoImpl;
import com.domain.Score;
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

@WebServlet("/getScoreServlet")
public class GetScoreServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        //获取前台提交的商品id
        int id = Integer.parseInt(request.getParameter("product_id"));
        //根据商品id查询并封装
        List<Scoreshow> scorelist = new UserDaoImpl().findScoreNumberByid(id);
        //完善信息
        for (Scoreshow so : scorelist){
            User user = new User();
            user = new UserDaoImpl().findUserByid(so.getUser_id());
            so.setUsername (user.getUsername());
            so.setImagepath(user.getImagepath());
        }
        //转化为json对象发回前端
        JSONArray json = JSONArray.fromObject(scorelist);
        //使用方法变化字符串
        String  result  =  json.toString();
/*        ObjectMapper mapper = new ObjectMapper();
        String result = mapper.writeValueAsString(scorelist);*/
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