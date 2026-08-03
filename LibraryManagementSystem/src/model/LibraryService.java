package model;

import java.util.ArrayList;
import java.util.Scanner;

public class LibraryService implements LibraryOperations {

    ArrayList<Book> books = new ArrayList<>();

    Scanner sc = new Scanner(System.in);

    @Override
    public void addBook() {

        System.out.print("Enter Book Id : ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Book Title : ");
        String title = sc.nextLine();

        System.out.print("Enter Author : ");
        String author = sc.nextLine();

        Book book = new Book(id, title, author);

        books.add(book);

        System.out.println("Book Added Successfully.");
    }

    @Override
    public void issueBook() {

        System.out.print("Enter Book Id : ");
        int id = sc.nextInt();

        for(Book b : books){

            if(b.getId()==id){

                if(b.isIssued()){
                    System.out.println("Book Already Issued.");
                }else{
                    b.setIssued(true);
                    System.out.println("Book Issued Successfully.");
                }
                return;
            }

        }

        System.out.println("Book Not Found.");

    }

    @Override
    public void returnBook() {

        System.out.print("Enter Book Id : ");
        int id = sc.nextInt();

        for(Book b: books){

            if(b.getId()==id){

                if(!b.isIssued()){
                    System.out.println("Book is already available.");
                }else{
                    b.setIssued(false);
                    System.out.println("Book Returned Successfully.");
                }
                return;
            }

        }

        System.out.println("Book Not Found.");

    }

    @Override
    public void searchBook() {

        System.out.print("Enter Book Id : ");
        int id = sc.nextInt();

        for(Book b : books){

            if(b.getId()==id){

                System.out.println(b);
                return;

            }

        }

        System.out.println("Book Not Found.");

    }

    @Override
    public void displayBooks() {

        if(books.isEmpty()){
            System.out.println("No Books Available.");
            return;
        }

        for(Book b : books){

            System.out.println("--------");
            System.out.println(b);

        }

    }
}
