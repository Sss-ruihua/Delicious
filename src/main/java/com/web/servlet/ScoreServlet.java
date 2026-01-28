package com.web.servlet;

import com.dao.impl.UserDaoImpl;
import com.domain.ResultInfo;
import com.domain.Score;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.service.impl.UserServiceImpl;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

@WebServlet("/scoreServlet")
public class ScoreServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Score score = new Score();
        //封装前台提交的数据为 评论内容scoretext 评论心数score_number 评论人username
        score.setContent(request.getParameter("scoretext"));
        score.setScore(Integer.parseInt(request.getParameter("score_number")));
        score.setUserid(new UserDaoImpl().findByUsername(request.getParameter("username")).getId());
        score.setProduct_id(Integer.parseInt(request.getParameter("product_id")));
        String format_time = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date().getTime());
        score.setMain_time(format_time);
        //调用service
        UserServiceImpl service = new UserServiceImpl();
        int i = service.scoremethod(score);
        //判断并响应数据
        ResultInfo info = new ResultInfo();
        if (i==1){
            info.setFlag(true);
        }else {
            info.setFlag(false);
            info.setErrorMsg("评论保存异常");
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