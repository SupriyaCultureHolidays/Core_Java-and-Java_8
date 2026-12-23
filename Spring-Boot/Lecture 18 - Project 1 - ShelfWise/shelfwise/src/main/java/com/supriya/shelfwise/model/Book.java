package com.supriya.shelfwise.model;

public class Book {
    private Long id;
    private String isbn;
    private String title;
    private String author;
    private Category category;
    private int totalCopies;
    private int availableCopies;

    public enum Category {
        FICTION, SCIENCE, HISTORY, TECHNOLOGY, OTHER;
    }

}
