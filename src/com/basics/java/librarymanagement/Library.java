package com.basics.java.librarymanagement;


import java.util.ArrayList;
import java.util.Scanner;

public class Library implements LibraryOperations {

    private ArrayList<Book> books;
    private Scanner sc;
    private FileManager fileManager;

    public Library() {

        fileManager = new FileManager();

        books = fileManager.loadBooks();

        sc = new Scanner(System.in);
    }

    @Override
    public void addBook() {

    	    System.out.println("------ Add Book ------");

    	    System.out.print("Enter Book ID : ");
    	    int id = sc.nextInt();
    	    sc.nextLine();

    	    
    	    for (Book b : books) {

    	        if (b.getBookId() == id) {

    	            System.out.println("Book ID Already Exists.");
    	            return;
    	        }
    	    }

    	    System.out.print("Enter Book Name : ");
    	    String name = sc.nextLine();

    	    System.out.print("Enter Author Name : ");
    	    String author = sc.nextLine();

    	    System.out.print("Enter Category : ");
    	    String category = sc.nextLine();

    	   
    	    Book book = new Book(id, name, author, category, true);

    	  
    	    books.add(book);

    	    //save a file 
    	    fileManager.saveBooks(books);

    	    System.out.println();
    	    System.out.println("Book Added Successfully.");

    }

    @Override
    public void searchBook() {
    	System.out.println("----- Search Book -----");

        System.out.print("Enter Book ID : ");
        int id = sc.nextInt();

        boolean found = false;

        for (Book book : books) {

            if (book.getBookId() == id) {

                book.displayBook();
                found = true;
                break;
            }
        }

        if (!found) {

            System.out.println("Book Not Found.");

        }
    }

    @Override
    public void issueBook() {
    	System.out.println("----- Issue Book -----");

        System.out.print("Enter Book ID : ");
        int id = sc.nextInt();

        boolean found = false;

        for (Book book : books) {

            if (book.getBookId() == id) {

                found = true;

                if (book.isAvailable()) {

                    book.setAvailable(false);

                    fileManager.saveBooks(books);

                    System.out.println("Book Issued Successfully.");

                } else {

                    System.out.println("Book Already Issued.");

                }

                break;
            }
        }

        if (!found) {

            System.out.println("Book Not Found.");

        }

    }

    @Override
    public void returnBook() {
    	System.out.println("----- Return Book -----");

        System.out.print("Enter Book ID : ");
        int id = sc.nextInt();

        boolean found = false;

        for (Book book : books) {

            if (book.getBookId() == id) {

                found = true;

                if (!book.isAvailable()) {

                    book.setAvailable(true);

                    fileManager.saveBooks(books);

                    System.out.println("Book Returned Successfully.");

                } else {

                    System.out.println("Book is Already Available.");

                }

                break;
            }
        }

        if (!found) {

            System.out.println("Book Not Found.");

        }

    }

    @Override
    public void displayAvailableBooks() {
    	System.out.println("----- Available Books -----");

        boolean found = false;

        for (Book book : books) {

            if (book.isAvailable()) {

                book.displayBook();

                found = true;

            }

        }

        if (!found) {

            System.out.println("No Books Available.");

        }

    }

}