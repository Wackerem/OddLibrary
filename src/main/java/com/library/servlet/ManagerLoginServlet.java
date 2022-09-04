package com.library.servlet;

import com.library.service.UserService;
import com.library.service.impl.ManagerLoginServiceImpl;
import com.library.utils.ThymeleafUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.thymeleaf.context.Context;

import java.io.IOException;

@WebServlet("/admin_login")
public class ManagerLoginServlet extends HttpServlet {
    UserService service;
    @Override
    public void init() throws ServletException {
        service = new ManagerLoginServiceImpl();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Cookie[] cookies = req.getCookies();
        if(cookies != null){
            String username = null;
            String password = null;
            for (Cookie cookie : cookies) {
                if(cookie.getName().equals("username")) username = cookie.getValue();
                if(cookie.getName().equals("password")) password = cookie.getValue();
            }
            if(username != null && password != null){
                if(service.auth(username,password, req.getSession())){
                    resp.sendRedirect("manager");
                    return;
                }
            }
        }
        Context context = new Context();
        if(req.getSession().getAttribute("m-login-failure") != null){
            context.setVariable("failure",true);
            req.removeAttribute("m-login-failure");
        }
        ThymeleafUtil.process("manager login.html",context, resp.getWriter());
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("m-username");
        String password = req.getParameter("m-password");
        String remember = req.getParameter("remember-me");
        if(service.auth(username,password, req.getSession())){
            if(remember != null){
                Cookie cookie_username = new Cookie("username", username);
                cookie_username.setMaxAge(60 * 60 * 24 * 7);
                Cookie cookie_password = new Cookie("password", password);
                cookie_password.setMaxAge(60 * 60 * 24 * 7);
                resp.addCookie(cookie_username);
                resp.addCookie(cookie_password);
            }

            resp.sendRedirect("manager");
        }else {
            req.getSession().setAttribute("m-login-failure",new Object());
            this.doGet(req,resp);
        }
    }
}
