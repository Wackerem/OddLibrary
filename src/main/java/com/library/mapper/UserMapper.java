package com.library.mapper;

import com.library.entity.*;
import org.apache.ibatis.annotations.*;

import java.util.List;

public interface UserMapper {
    @Select("select * from user where username= #{username} and password= #{password}")
    User getUser(@Param("username") String username,@Param("password") String password);

    @Insert("insert into user(username,password) values(#{username},#{password})")
    int addUser(@Param("username") String username,@Param("password") String password);

    @Select("select * from manager where username= #{username} and password= #{password}")
    Manager getAdmin(@Param("username") String username, @Param("password") String password);

    @Results({
            @Result(column = "id", property = "id"),
            @Result(column = "bid",property = "book_id"),
            @Result(column = "title",property = "book_name"),
            @Result(column = "time",property = "time"),
            @Result(column = "sid",property = "student_id"),
            @Result(column = "name",property = "student_name")
    }
    )
    @Select("select * from borrow, book, student where borrow.bid = book.bid and borrow.sid = student.sid")
    List<Borrow> getBorrowList();

    @Delete("delete from borrow where id = #{id}")
    void deleteBorrow(String id);

    @Select("select * from student")
    List<Student> getStudentList();

    @Select("select * from book")
    List<Book> getBookList();

    @Insert("insert into borrow (sid,bid,time) values (#{sid},#{bid},NOW())")
    void addBorrow(@Param("sid") int sid,@Param("bid") int bid);

    @Delete("delete from book where bid = #{bid}")
    void deleteBook(int bid);

    @Insert("insert into book (title,author,description,price) values (#{title},#{author},#{description},#{price})")
    void addBook(@Param("title")String title,@Param("description") String description,@Param("price") double price,@Param("author") String author);

}
