package com.web.servlet;

import com.dao.impl.UserDaoImpl;
import com.domain.ResultInfo;
import com.domain.User;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.service.impl.UserServiceImpl;
import com.util.Md5Util;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/laterPasswordServlet")
public class LaterPasswordServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        //获取前台提交选择
        String choose = request.getParameter("choose");
        if (choose.equals("2")){
            //邮箱验证
            String newPassword = request.getParameter("new_password");
            //验证状态
            String Uuid = request.getHeader("referer");
            String s = Uuid.split("=")[1];
            //调用service返回用户状态码
            ResultInfo info = new ResultInfo();
            if (new UserServiceImpl().UserFlagByUuid(s)!=1){
                info.setFlag(false);
                info.setErrorMsg("非法操作");
                ObjectMapper mapper = new ObjectMapper();

                response.setContentType("application/json;charset=utf-8");
                mapper.writeValue(response.getOutputStream(), info);
                return;
            }
            //调用dao直接修改
            int i = new UserDaoImpl().laterPassword(s, newPassword);
            //响应
            if (i==1){
                info.setFlag(true);
                request.getSession().removeAttribute("user");
            }else {
                info.setFlag(false);
                info.setErrorMsg("非法操作");
            }
            ObjectMapper mapper = new ObjectMapper();

            response.setContentType("application/json;charset=utf-8");
            mapper.writeValue(response.getOutputStream(), info);
        }else {
            //密码验证
            ResultInfo info = new ResultInfo();
            //校验验证码
            String check = request.getParameter("check");
            HttpSession session = request.getSession();
            String checkcodeServer = (String) session.getAttribute("CHECKCODE_SERVER");
            session.removeAttribute("CHECKCODE_SERVER");
            if (checkcodeServer==null || !checkcodeServer.equals(check)){
                //验证码错误
                info.setFlag(false);
                info.setErrorMsg("验证码错误！");
                ObjectMapper mapper = new ObjectMapper();
                String json = mapper.writeValueAsString(info);
                response.setContentType("application/json;charset=utf-8");
                response.getWriter().write(json);
                return;
            }
            //通过user查找用户
            User user = new UserDaoImpl().findByUsername(request.getParameter("username"));
            try {
                if (!user.getPassword().equals(Md5Util.encodeByMd5(request.getParameter("old_password")))){
                    //旧密码错误
                    info.setFlag(false);
                    info.setErrorMsg("旧密码错误！");
                    ObjectMapper mapper = new ObjectMapper();
                    String json = mapper.writeValueAsString(info);
                    response.setContentType("application/json;charset=utf-8");
                    response.getWriter().write(json);
                    return;
                }
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
            //更改密码
            new UserDaoImpl().laterPassword(user.getUuid(),request.getParameter("new_password"));
            request.getSession().removeAttribute("user");
            //响应
            info.setFlag(true);
            ObjectMapper mapper = new ObjectMapper();
            String json = mapper.writeValueAsString(info);
            response.setContentType("application/json;charset=utf-8");
            response.getWriter().write(json);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        this.doGet(request, response);
    }
}