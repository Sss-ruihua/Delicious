package com.web.servlet;

import com.domain.ResultInfo;
import com.domain.User;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.service.impl.UserServiceImpl;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/sendEmailServlet")
public class SendEmailServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        //0.验证码校验
        String check = request.getParameter("check");
        HttpSession session = request.getSession();
        String checkcodeServer = (String) session.getAttribute("CHECKCODE_SERVER");
        session.removeAttribute("CHECKCODE_SERVER");
        if (checkcodeServer==null || !checkcodeServer.equals(check)){
            //验证码错误
            ResultInfo info = new ResultInfo();
            info.setFlag(false);
            info.setErrorMsg("验证码错误！");
            ObjectMapper mapper = new ObjectMapper();
            String json = mapper.writeValueAsString(info);
            response.setContentType("application/json;charset=utf-8");
            response.getWriter().write(json);
            return;
        }
        //0.5用户状态码校验
       User user =(User)session.getAttribute("user");
  /*       if (user.getFlag().equals("1")){
            //状态码已为1
            ResultInfo info = new ResultInfo();
            info.setFlag(false);
            info.setErrorMsg("邮件已发送，请前往邮箱验证！");
            ObjectMapper mapper = new ObjectMapper();
            String json = mapper.writeValueAsString(info);
            response.setContentType("application/json;charset=utf-8");
            response.getWriter().write(json);
            return;
        }*/
        ResultInfo info = new ResultInfo();
        if (user.getFlag().equals("1")){
            info.setFlag(false);
            info.setErrorMsg("邮件已发送，请勿重复操作");
            ObjectMapper mapper = new ObjectMapper();

            response.setContentType("application/json;charset=utf-8");
            mapper.writeValue(response.getOutputStream(), info);
            return;
        }
        //判断提交数据选择验证的类型
        String choose = request.getParameter("choose");
        if (choose.equals("2")){
            //邮箱验证
            String username = request.getParameter("username");
            //调用service
            UserServiceImpl service = new UserServiceImpl();
            boolean flag = service.sendEmail(username);
            //响应数据
            if (flag){
                info.setFlag(true);
            }else {
                info.setFlag(false);
                info.setErrorMsg("修改密码异常");
            }
            //给前端响应信息
            ObjectMapper mapper = new ObjectMapper();

            response.setContentType("application/json;charset=utf-8");
            mapper.writeValue(response.getOutputStream(),info);
            return;
        }
        if (choose.equals("1")){

        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        this.doGet(request, response);
    }
}