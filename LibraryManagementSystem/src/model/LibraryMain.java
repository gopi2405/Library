package model;

import java.util.Scanner;

public class LibraryMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        LibraryOperations library = new LibraryService();

        int choice;

        do {

            System.out.println("\n===== Library Management System =====");

            System.out.println("1. Add Book");
            System.out.println("2. Issue Book");
            System.out.println("3. Return Book");
            System.out.println("4. Search Book");
            System.out.println("5. Display Books");
            System.out.println("6. Exit");

            System.out.print("Enter Choice : ");

            choice = sc.nextInt();

            switch(choice){

                case 1:
                    library.addBook();
                    break;

                case 2:
                    library.issueBook();
                    break;

                case 3:
                    library.returnBook();
                    break;

                case 4:
                    library.searchBook();
                    break;

                case 5:
                    library.displayBooks();
                    break;

                case 6:
                    System.out.println("Thank You...");
                    break;

                default:
                    System.out.println("Invalid Choice");

            }

        }while(choice!=6);

    }
}
