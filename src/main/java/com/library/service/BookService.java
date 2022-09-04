package com.library.service;

import com.library.entity.Book;
import com.library.entity.Borrow;
import com.library.entity.Student;

import java.util.List;

public interface BookService {
    List<Borrow> getBorrowList();
    void returnBook(String id);
    //过滤
    List<Book> getActiveBookList();
    List<Student> getStudentList();
    void addBorrow(int sid,int bid);
    List<Book> getBookList();
    void deleteBook(int bid);
    void addBook(String title,String description,double price,String author);
}
