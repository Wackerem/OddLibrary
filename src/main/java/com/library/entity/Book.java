package com.library.entity;

import lombok.Data;

@Data
public class Book {
    int bid;
    String title;
    String author;
    String description;
    String state;
    double price;
}
