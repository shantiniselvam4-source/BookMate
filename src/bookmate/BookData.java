// File: BookData.java
package bookmate;

import java.util.ArrayList;
import java.util.List;

public class BookData {
    public static List<Book> loadAllBooks() {
        List<Book> books = new ArrayList<>();

        // R1, R2: Tell Me It’s Right
        books.add(new Book(
                "Tell Me It’s Right",
                "Author A",
                "Romance",
                "ENGLISH", // FIXED
                "PHYSICAL", // FIXED
                "TEEN",
                "EMOTIONAL",
                220,
                "NEW READER", // FIXED
                "A contemporary romance exploring first love and self-discovery.",
                "Local Bookstore"
        ));

        // R3, R4: Tenggelamnya Kapal Van der Wijck
        books.add(new Book(
                "Tenggelamnya Kapal Van der Wijck",
                "Haji Abdul Muis",
                "Romance",
                "MALAY", // FIXED
                "PHYSICAL", // FIXED
                "ADULT",
                "EMOTIONAL",
                320,
                "NEW READER", // FIXED
                "Classic Malay novel of tragic love and social barriers.",
                "Local Malay Bookshop"
        ));

        // R5, R6: Thariq Ridzuwan Commando's : His Treasure
        books.add(new Book(
                "Thariq Ridzuwan Commando's : His Treasure",
                "Thariq Ridzuwan",
                "Romance",
                "MALAY", // FIXED
                "PHYSICAL", // FIXED
                "ADULT",
                "HAPPY",
                260,
                "NEW READER", // FIXED
                "A romantic adventure with action elements and heartfelt moments.",
                "Online Mall"
        ));

        // R7, R8: Harry Potter and The Sorcerer’s Stone
        books.add(new Book(
                "Harry Potter and The Sorcerer’s Stone",
                "J. K. Rowling",
                "Fantasy",
                "ENGLISH", // FIXED
                "PHYSICAL", // FIXED
                "TEEN",
                "ADVENTUROUS",
                309,
                "NEW READER", // FIXED
                "Young wizard begins his journey at Hogwarts; magic and friendship.",
                "Major Bookstore"
        ));

        // R9, R10: Puteri Salju dan 7 Orang Kerdil
        books.add(new Book(
                "Puteri Salju dan 7 Orang Kerdil",
                "Traditional (Adaptation)",
                "Fantasy",
                "MALAY", // FIXED
                "PHYSICAL", // FIXED
                "KIDS",
                "HAPPY",
                96,
                "NEW READER", // FIXED
                "Malay-adapted fairy tale of Snow White and seven dwarfs for kids.",
                "Children's Bookstore"
        ));

        // R11, R12: The Hunger Games
        books.add(new Book(
                "The Hunger Games",
                "Suzanne Collins",
                "Fantasy",
                "ENGLISH", // FIXED
                "E-BOOK", // FIXED
                "ADULT",
                "ADVENTUROUS",
                374,
                "NEW READER", // FIXED
                "Dystopian adventure where a young heroine must survive deadly games.",
                "E-Book Store"
        ));

        // R13, R14: Miss Peregrine’s Home for Peculiar Children
        books.add(new Book(
                "Miss Peregrine’s Home for Peculiar Children",
                "Ransom Riggs",
                "Mystery",
                "ENGLISH", // FIXED
                "PHYSICAL", // FIXED
                "ADULT",
                "ADVENTUROUS",
                352,
                "EXPERIENCED READER", // FIXED
                "A mysterious orphanage, peculiar children, and time loops.",
                "Major Bookstore"
        ));

        // R15, R16: Garam
        books.add(new Book(
                "Garam",
                "Local Author",
                "Mystery",
                "MALAY", // FIXED
                "PHYSICAL", // FIXED
                "ADULT",
                "ADVENTUROUS",
                310,
                "NEW READER", // FIXED
                "A chilling mystery story set in a coastal town where salt plays a role.",
                "Local Shop"
        ));

        // R17, R18: Lengloi
        books.add(new Book(
                "Lengloi",
                "Horror Writer",
                "Horror",
                "MALAY", // FIXED
                "PHYSICAL", // FIXED
                "ADULT",
                "ADVENTUROUS",
                260,
                "EXPERIENCED READER", // FIXED
                "A Malay horror tale that explores old village legends and unsettling events.",
                "Horror Specialty Store"
        ));

        // R19, R20: Winter Garden
        books.add(new Book(
                "Winter Garden",
                "Kristin Hannah",
                "Historical",
                "ENGLISH", // FIXED
                "E-BOOK", // FIXED
                "ADULT",
                "SAD",
                368,
                "NEW READER", // FIXED
                "A moving historical story interwoven with family secrets and war-time past.",
                "E-Book Store"
        ));

        return books;
    }

    public static Book findByTitle(List<Book> books, String title) {
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) return b;
        }
        return null;
    }
}