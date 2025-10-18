import baitapjava.Author;
import baitapjava.Book;


public class Test {


    public static void main(String[] args) {
//Author au1 = new Author("hao","hao@gmai.com", 'm');
//   System.out.println(au1);
            //      au1.setEmail("hao@gmail.com");  // Test setter
            //    System.out.println("name is: " + au1.getName());     // Test getter
            //    System.out.println("email is: " + au1.getemail());   // Test getter
            //  System.out.println("gender is: " + au1.getGender()); // Test getter
            Author ahTeck = new Author("Tan Ah Teck", "ahteck@nowhere.com", 'm');
            System.out.println(ahTeck);  // Author's toString()

            Book dummyBook = new Book("Java for dummy", ahTeck, 19.95, 99);  // Test Book's Constructor
            System.out.println(dummyBook);  // Test Book's toString()

// Test Getters and Setters
            dummyBook.setPrice(29.95);
            dummyBook.setQty(28);
            System.out.println("name is: " + dummyBook.getName());
            System.out.println("price is: " + dummyBook.getPrice());
            System.out.println("qty is: " + dummyBook.getQty());
            System.out.println("Author is: " + dummyBook.getAuthor());  // Author's toString()
            System.out.println("Author's name is: " + dummyBook.getAuthor().getName());
            System.out.println("Author's email is: " + dummyBook.getAuthor().getemail());

// Use an anonymous instance of Author to construct a Book instance
            Book anotherBook = new Book("more Java",
                    new Author("Paul Tan", "paul@somewhere.com", 'm'), 29.95);
            System.out.println(anotherBook);  // toString()
        }}

