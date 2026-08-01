package com.basics.java.librarymanagement;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class FileManager {

    private final String FILE_NAME = "books.txt";

    // Save books into file
    public void saveBooks(ArrayList<Book> books) {

        try {

            FileWriter fw = new FileWriter(FILE_NAME);
            BufferedWriter bw = new BufferedWriter(fw);

            for (Book book : books) {

                bw.write(book.getBookId() + ","
                        + book.getBookName() + ","
                        + book.getAuthor() + ","
                        + book.getCategory() + ","
                        + book.isAvailable());

                bw.newLine();
            }

            bw.close();
            fw.close();

        } catch (IOException e) {

            e.printStackTrace();

        }
    }

    // Load books from file
    public ArrayList<Book> loadBooks() {

        ArrayList<Book> books = new ArrayList<>();
        File file=new File(FILE_NAME);
        if(!file.exists()) {
        	return books;
        }

        try {

            FileReader fr = new FileReader(FILE_NAME);
            BufferedReader br = new BufferedReader(fr);

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                int id = Integer.parseInt(data[0]);
                String name = data[1];
                String author = data[2];
                String category = data[3];
                boolean available = Boolean.parseBoolean(data[4]);

                Book book = new Book(id, name, author, category, available);

                books.add(book);

            }

            br.close();
            fr.close();

        } catch (IOException e) {

            e.printStackTrace();

        }

        return books;
    }
}