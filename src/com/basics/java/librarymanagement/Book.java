package com.basics.java.librarymanagement;

public class Book {

	    private int bookId;
	    private String bookName;
	    private String author;
	    private String category;
	    private boolean available;

	    public Book() {

	    }

	    public Book(int bookId, String bookName, String author, String category, boolean available) {
	        this.bookId = bookId;
	        this.bookName = bookName;
	        this.author = author;
	        this.category = category;
	        this.available = available;
	    }



	    public int getBookId() {
	        return bookId;
	    }

	    public void setBookId(int bookId) {
	        this.bookId = bookId;
	    }

	    public String getBookName() {
	        return bookName;
	    }

	    public void setBookName(String bookName) {
	        this.bookName = bookName;
	    }

	    public String getAuthor() {
	        return author;
	    }

	    public void setAuthor(String author) {
	        this.author = author;
	    }

	    public String getCategory() {
	        return category;
	    }

	    public void setCategory(String category) {
	        this.category = category;
	    }

	    public boolean isAvailable() {
	        return available;
	    }

	    public void setAvailable(boolean available) {
	        this.available = available;
	    }
	    
	    public void displayBook() {
	        System.out.println("Book ID      : " + bookId);
	        System.out.println("Book Name    : " + bookName);
	        System.out.println("Author       : " + author);
	        System.out.println("Category     : " + category);
	        System.out.println("Available    : " + (available ? "Yes" : "No"));
	        System.out.println("--------------------------------------");
	        System.out.println();
	    }
	}

