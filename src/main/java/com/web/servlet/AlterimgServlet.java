package com.web.servlet;

import com.dao.impl.UserDaoImpl;
import com.domain.ResultInfo;
import com.domain.User;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mysql.jdbc.StringUtils;
import com.service.impl.UserServiceImpl;
import com.util.UuidUtil;
import org.apache.commons.beanutils.BeanUtils;

import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

@WebServlet("/alterimgServlet")
@MultipartConfig//支持文件上传操作
public class AlterimgServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
//1.获取用户信息并封装
        User user = new User();
        try {
            BeanUtils.populate(user,request.getParameterMap());
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
//2.获取上传的文件
        Part part = request.getPart("img");
        int i=0;
        boolean b = false;
        if (part != null){
            String filename = part.getSubmittedFileName();
            //文件格式校验
            if (!(filename.endsWith(".jpg")||filename.endsWith(".png"))){
                i = -2;
            }else {
                //为文件名重新赋值
                filename = UuidUtil.getUuid()+"_"+filename;
                //获取文件存放目录的真实路径
                String dirPath = this.getServletContext().getRealPath("/img");
                //保存文件
                part.write(dirPath + "/" + filename);
                System.out.println(dirPath + "/" + filename);
                //设置用户imagepath属性
                user.setImagepath("img/" + filename);

                //3.调用service的方法，进行更新
                 i = new UserServiceImpl().updateimg(user);
                //删除旧头像
                String oldpath = request.getParameter("path");
                b = deleteFiles(oldpath);
            }
        }
//4.设置响应
        ResultInfo info = new ResultInfo();
        User u = new UserDaoImpl().findByUsername(user.getUsername());
        if (i == 1 && b) {
            //修改成功
            info.setFlag(true);
            u.setPassword("");
            request.getSession().setAttribute("user", u);
        }else if (i==-2){
            //头像校验失败
            info.setFlag(false);
            info.setErrorMsg("文件格式不正确");
        } else {
            //修改异常
            info.setFlag(false);
            info.setErrorMsg("修改出现异常");
        }
        ObjectMapper mapper = new ObjectMapper();

        response.setContentType("application/json;charset=utf-8");
        response.sendRedirect("/newproject/mygrxx.html");
        mapper.writeValue(response.getOutputStream(), info);

    }
/*根据路径删除图片
* 参数：路径字符串
* 返回值：布尔
* */
public boolean deleteFiles(String pathName){
    if (pathName.equals("img/2f52b5f17e414515b9e00f8a83848dfd_v2-9f7eda006ecd434e3cf3f1d91cefec92_hd.gif"))return true;
    boolean flag = false;
    //根据路径创建文件对象
    File file = new File("D:\\IdeaProjects\\newproject\\target\\newproject-1.0-SNAPSHOT", pathName);
    //路径是个文件且不为空时删除文件
    if(file.isFile()&&file.exists()){
        flag = file.delete();
    }
    return flag;
}
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        this.doGet(request, response);
    }
}