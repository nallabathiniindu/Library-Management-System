package com.basics.java.librarymanagement;
import java.util.Scanner;

public class Main{

	    public static void main(String[] args) {

	            Library library = new Library();
	            Scanner sc = new Scanner(System.in);

	            while (true) {

	                System.out.println("\n===== Library Management System =====");
	                System.out.println("1. Add Book");
	                System.out.println("2. Search Book");
	                System.out.println("3. Issue Book");
	                System.out.println("4. Return Book");
	                System.out.println("5. Display Available Books");
	                System.out.println("6. Exit");

	                System.out.print("Enter your choice: ");
	                int choice = sc.nextInt();
	                switch (choice) {

	                case 1:
	                    library.addBook();
	                    break;

	                case 2:
	                    library.searchBook();
	                    break;

	                case 3:
	                    library.issueBook();
	                    break;

	                case 4:
	                    library.returnBook();
	                    break;

	                case 5:
	                    library.displayAvailableBooks();
	                    break;

	                case 6:
	                    System.out.println("Thank You! Visit Again.");
	                    sc.close();
	                    break;

	                default:
	                    System.out.println("Invalid Choice! Please Try Again.");
	            }

	            }
	        }

	    }

