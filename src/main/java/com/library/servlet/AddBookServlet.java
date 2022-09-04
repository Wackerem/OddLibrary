package com.library.servlet;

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

@WebServlet("/add-book")
public class AddBookServlet extends HttpServlet {
    BookService service;

    @Override
    public void init() throws ServletException {
        service = new BookServiceImpl();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        ThymeleafUtil.process("add-book.html",new Context(), resp.getWriter());
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String b_title = req.getParameter("b_title");
        String b_desc = req.getParameter("b_description");
        double b_price = Double.parseDouble(req.getParameter("b_price"));
        String b_author = req.getParameter("b_author");
        service.addBook(b_title,b_desc,b_price,b_author);
        resp.sendRedirect("books");
    }
}
