package com.library.servlet;

import com.library.service.UserService;
import com.library.service.impl.UserLoginServiceImpl;
import com.library.utils.ThymeleafUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.thymeleaf.context.Context;

import java.io.IOException;

@WebServlet("/login")
public class UserLoginServlet extends HttpServlet {
    UserService service;
    @Override
    public void init() throws ServletException {
        service = new UserLoginServiceImpl();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Context context = new Context();
        if(req.getSession().getAttribute("login-failure") != null){
            context.setVariable("failure",true);
            req.removeAttribute("login-failure");
        }
//        if (req.getSession().getAttribute("user") != null){
//            resp.sendRedirect("user");
//            return;
//        }
        ThymeleafUtil.process("user login.html",context, resp.getWriter());
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String remember = req.getParameter("remember-me");
        if(service.auth(username,password, req.getSession())){
            resp.sendRedirect("user");
        }else {
            req.getSession().setAttribute("login-failure",new Object());
            this.doGet(req,resp);
        }
    }
}
