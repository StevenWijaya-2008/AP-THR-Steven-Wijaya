package Question5;
import java.util.Stack;
import java.util.Scanner;

// 1. Base Class: Book
class Book {
    protected String title;
    protected String author;
    protected int yearOfPublication;

    public Book(String title, String author, int yearOfPublication) {
        if (title.length() < 255) {
            this.title = title;
        } else {
            System.out.println("Error: Judul terlalu panjang, dipotong menjadi 254 karakter.");
            this.title = title.substring(0, 254);
        }

        if (author.length() < 50) {
            this.author = author;
        } else {
            System.out.println("Error: Nama penulis terlalu panjang, dipotong menjadi 49 karakter.");
            this.author = author.substring(0, 49);
        }
        
        if (yearOfPublication > 1800 && yearOfPublication < 2026) {
            this.yearOfPublication = yearOfPublication;
        } else {
            System.out.println("Error: Tahun rilis diatur ke nilai default 2000 karena input tidak valid.");
            this.yearOfPublication = 2000;
        }
    }

    public void getInfo() {
        System.out.println("Title: " + this.title);
        System.out.println("Author: " + this.author);
        System.out.println("Year of Publication: " + this.yearOfPublication);
    }
}


class GeneralBook extends Book {
    private String genre;

    public GeneralBook(String title, String author, int year, String genre) {
        super(title, author, year);

        if (genre.length() <= 30) {
            this.genre = genre;
        } else {
            System.out.println("Error: Genre terlalu panjang, dipotong menjadi 30 karakter.");
            this.genre = genre.substring(0, 30);
        }
    }

    @Override
    public void getInfo() {
        super.getInfo();
        System.out.println("Genre: " + this.genre);
    }
}


class ChildrenBook extends Book {
    private int minAge;
    private boolean hasVisualisation;

    public ChildrenBook(String title, String author, int year, int minAge, boolean hasVis) {
        super(title, author, year);
        if (minAge > 3 && minAge < 12) {
            this.minAge = minAge;
        } else {
            System.out.println("Error: Usia minimum tidak valid, diatur ke nilai default 5.");
            this.minAge = 5;
        }
        this.hasVisualisation = hasVis;
    }

    @Override
    public void getInfo() {
        super.getInfo();
        System.out.println("Minimum Age: " + this.minAge);
        System.out.println("Has Visualisation: " + (this.hasVisualisation ? "Yes" : "No"));
    }
}


public class CodeQ5 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Stack<Book> library = new Stack<>();

        library.push(new Book("Why Black Moves First", "Wesley So", 2025));
        library.push(new GeneralBook("Inside Black Mesa", "Dr. Isaac Kleiner", 1997, "Documentary"));
        library.push(new ChildrenBook("Got Science?", "Rachel Dawes", 2015, 5, true));
        library.push(new GeneralBook("The History of Java", "Thomas Stamford Raffles", 1817, "History"));
        library.push(new ChildrenBook("Where the Wild Things Are", "Maurice Sendak", 1963, 6, true));

        int choice = 0;

        while (choice != 4) {
            System.out.println("=== ALEXANDRIA LIBRARY RESTORATION ===");
            System.out.println("1. View All Books");
            System.out.println("2. Add a New Book");
            System.out.println("3. Delete a Book");
            System.out.println("4. Exit");
            System.out.print("Select action: ");

            try {
                choice = scan.nextInt();
                scan.nextLine();

                switch (choice) {
                    case 1:
                        System.out.println("\n=== LIBRARY ARCHIVE ===");
                        if (library.isEmpty()) {
                            System.out.println("The library is empty.\n");
                        } else {
                            for (int i = 0; i < library.size(); i++) {
                                System.out.println("Book #" + (i + 1));
                                library.get(i).getInfo();
                                System.out.println();
                            }
                        }
                        break;

                    case 2:
                        System.out.println("\nSelect Book Category:");
                        System.out.println("1. Standard Book (No specific category)");
                        System.out.println("2. General Book");
                        System.out.println("3. Children Book");
                        System.out.print(">> ");
                        int cat = scan.nextInt();
                        scan.nextLine();

                        System.out.print("Title: ");
                        String t = scan.nextLine();
                        System.out.print("Author: ");
                        String a = scan.nextLine();
                        System.out.print("Year (1801-2025): ");
                        int y = scan.nextInt();
                        scan.nextLine();

                        if (cat == 1) {
                            library.push(new Book(t, a, y)); 
                            System.out.println("Standard book added successfully!\n");
                            
                        } else if (cat == 2) {
                            System.out.print("Genre: ");
                            String g = scan.nextLine();
                            library.push(new GeneralBook(t, a, y, g)); 
                            System.out.println("General book added successfully!\n");
                            
                        } else if (cat == 3) {
                            System.out.print("Minimum Age (4-11): ");
                            int mAge = scan.nextInt();
                            System.out.print("Has Visualisation (true/false): ");
                            boolean vis = scan.nextBoolean();
                            library.push(new ChildrenBook(t, a, y, mAge, vis));
                            System.out.println("Children book added successfully!\n");
                            
                        } else {
                            System.out.println("Invalid category.\n");
                        }
                        break;

                    case 3:
                        if (library.isEmpty()) {
                            System.out.println("Nothing to delete.\n");
                            break;
                        }
                        System.out.print("Enter the Book # to delete (1 - " + library.size() + "): ");
                        int delIndex = scan.nextInt();
                        scan.nextLine();

                        if (delIndex > 0 && delIndex <= library.size()) {
                            library.remove(delIndex - 1); 
                            System.out.println("Book deleted successfully!\n");
                        } else {
                            System.out.println("Invalid Book #.\n");
                        }
                        break;

                    case 4:
                        System.out.println("Program exited. Goodbye!");
                        break;
                }
            } catch (Exception e) {
                System.out.println("Invalid input. Please try again.\n");
                scan.nextLine();
            }
        }
        scan.close();
    }
}