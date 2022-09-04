package com.library.servlet;

import com.library.entity.Manager;
import com.library.service.BookService;
import com.library.service.impl.BookServiceImpl;
import com.library.utils.ThymeleafUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.thymeleaf.context.Context;

import java.io.IOException;

@WebServlet("/manager")
public class ManagerServlet extends HttpServlet {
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
        context.setVariable("borrow_list",service.getBorrowList());
        context.setVariable("book_count",service.getBookList().size());
        context.setVariable("student_count",service.getStudentList().size());

        ThymeleafUtil.process("manager.html",context, resp.getWriter());
    }
}
