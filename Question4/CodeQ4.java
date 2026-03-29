package Question4;
class Product {
    protected String title;
    protected int releaseYear;
    protected double price;

    public Product(String title, int releaseYear, double price) {
        if (title.length() < 255) {
            this.title = title;
        } else {
            System.out.println("Error: Judul terlalu panjang, dipotong menjadi 254 karakter.");
            this.title = title.substring(0, 255);
        }

        if (releaseYear > 1800 && releaseYear < 2026) {
            this.releaseYear = releaseYear;
        } else {
            System.out.println("Error: Tahun rilis diatur ke nilai default 2000 karena input tidak valid.");
            this.releaseYear = 2000;    
        }
        
        this.price = price;
    }

    public void getDescription() {
        System.out.println("Title: " + this.title);
        System.out.println("releaseYear: " + this.releaseYear);
        System.out.println("Price: " + (int)this.price);
    }
}


class Dvd extends Product {
    private double runtime;

    public Dvd(String title, int releaseYear, double price, double runtime) {
        super(title, releaseYear, price);
        if (runtime < 720) {
            this.runtime = runtime;
        } else {
            System.out.println("Error: Runtime diatur ke nilai default 720 karena input tidak valid.");
            this.runtime = 720;
        }
    }

    @Override
    public void getDescription() {
        super.getDescription();
        System.out.println("Runtime: " + (int)this.runtime + " minutes\n");
    }
}


class Magazine extends Product {
    private String author;
    private int numPages;

    public Magazine(String title, int releaseYear, double price, String author, int numPages) {
        super(title, releaseYear, price);
        if (author.length() < 50) {
            this.author = author;
        } else {
            System.out.println("Error: Nama penulis terlalu panjang, dipotong menjadi 49 karakter.");
            this.author = author.substring(0, 50);
        }
        this.numPages = numPages;
    }

    @Override
    public void getDescription() {
        super.getDescription();
        System.out.println("Author: " + this.author);
        System.out.println("Number of Pages: " + this.numPages + "\n");
    }
}


class Vinyl extends Product {
    private int size;

    public Vinyl(String title, int releaseYear, double price, int size) {
        super(title, releaseYear, price);
        if (size <= 12) {
            this.size = size;
        } else {
            System.out.println("Error: Ukuran diatur ke nilai default 12 karena input tidak valid.");
            this.size = 12;
        }
    }

    @Override
    public void getDescription() {
        super.getDescription();
        System.out.println("Size in inches: " + this.size + "\n");
    }
}


public class CodeQ4 {
    public static void main(String[] args) {
        Dvd item1 = new Dvd("Baby be Mine", 1982, 50000, 4);
        Magazine item2 = new Magazine("Nintendo Power #82", 1997, 25000, "Nintendo", 36);
        Vinyl item3 = new Vinyl("Song of The Wind", 1967, 350000, 12);

        item1.getDescription();
        item2.getDescription();
        item3.getDescription();
    }
}