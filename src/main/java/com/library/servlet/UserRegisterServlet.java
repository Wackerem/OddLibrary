package com.library.servlet;

import com.library.service.UserService;
import com.library.service.impl.UserRegisterServiceImpl;
import com.library.utils.ThymeleafUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.thymeleaf.context.Context;

import java.io.IOException;
import java.util.Objects;

@WebServlet("/register")
public class UserRegisterServlet extends HttpServlet {
    UserService service;
    @Override
    public void init() throws ServletException {
        service = new UserRegisterServiceImpl();
    }
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Context context = new Context();
        if(req.getSession().getAttribute("register-failure") != null){
            context.setVariable("failure",true);
            req.removeAttribute("register-failure");
        }
        ThymeleafUtil.process("user register.html",context, resp.getWriter());
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String register = req.getParameter("register");
        if(Objects.equals(register, "xwj666")){
            if (password.length()>=6){
                if(service.auth(username,password, req.getSession())){
                    resp.getWriter().write("register success!");
                }
            }
            else {
                req.getSession().setAttribute("register-failure",new Object());
                this.doGet(req,resp);
            }
        }
        else {
            req.getSession().setAttribute("register-failure",new Object());
            this.doGet(req,resp);
        }
    }
}
