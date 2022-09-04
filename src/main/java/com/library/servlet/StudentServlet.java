package com.library.servlet;

import com.library.entity.Manager;
import com.library.service.BookService;
import com.library.service.UserService;
import com.library.service.impl.BookServiceImpl;
import com.library.utils.ThymeleafUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.thymeleaf.context.Context;

import java.io.IOException;

@WebServlet("/students")
public class StudentServlet extends HttpServlet {
    BookService service;

    @Override
    public void init() throws ServletException {
        service = new BookServiceImpl();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Context context = new Context();
        Manager manager = (Manager) req.getSession().getAttribute("manager");
        context.setVariable("nickname","尊敬的："+manager.getNickname());
        context.setVariable("student_list",service.getStudentList());
        ThymeleafUtil.process("students.html",context, resp.getWriter());
    }
}
