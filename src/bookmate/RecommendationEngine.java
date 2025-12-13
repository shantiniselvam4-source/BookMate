// File: RecommendationEngine.java
package bookmate;

import java.util.List;

public class RecommendationEngine {
    private List<Book> allBooks;

    public RecommendationEngine(List<Book> books) {
        this.allBooks = books;
    }

    /**
     * Recommends a book based on a strict set of 20 rules (R1-R20).
     * It checks the user's preferences against each rule in order.
     * The first rule that matches determines the recommendation.
     */
    public Book recommend(String language, String device, String age, String mood, String genre, String pages, String experience) {
        String recommendedTitle = null;

        // --- R1 to R20: Rule-based logic (FIXED STRINGS) ---
        // Note: Genre and Pages are not used in the rules, but are kept as parameters.

        if ("ENGLISH".equalsIgnoreCase(language) && "PHYSICAL".equalsIgnoreCase(device) && "TEEN".equalsIgnoreCase(age) && "EMOTIONAL".equalsIgnoreCase(mood) && "NEW READER".equalsIgnoreCase(experience)) {
            recommendedTitle = "Tell Me It’s Right"; // R1
        } else if ("ENGLISH".equalsIgnoreCase(language) && "PHYSICAL".equalsIgnoreCase(device) && "ADULT".equalsIgnoreCase(age) && "HAPPY".equalsIgnoreCase(mood) && "EXPERIENCED READER".equalsIgnoreCase(experience)) {
            recommendedTitle = "Tell Me It’s Right"; // R2
        } else if ("MALAY".equalsIgnoreCase(language) && "PHYSICAL".equalsIgnoreCase(device) && "ADULT".equalsIgnoreCase(age) && "EMOTIONAL".equalsIgnoreCase(mood) && "NEW READER".equalsIgnoreCase(experience)) {
            recommendedTitle = "Tenggelamnya Kapal Van der Wijck"; // R3
        } else if ("MALAY".equalsIgnoreCase(language) && "E-BOOK".equalsIgnoreCase(device) && "TEEN".equalsIgnoreCase(age) && "HAPPY".equalsIgnoreCase(mood) && "EXPERIENCED READER".equalsIgnoreCase(experience)) {
            recommendedTitle = "Tenggelamnya Kapal Van der Wijck"; // R4
        } else if ("MALAY".equalsIgnoreCase(language) && "PHYSICAL".equalsIgnoreCase(device) && "ADULT".equalsIgnoreCase(age) && "HAPPY".equalsIgnoreCase(mood) && "NEW READER".equalsIgnoreCase(experience)) {
            recommendedTitle = "Thariq Ridzuwan Commando's : His Treasure"; // R5
        } else if ("ENGLISH".equalsIgnoreCase(language) && "E-BOOK".equalsIgnoreCase(device) && "TEEN".equalsIgnoreCase(age) && "EMOTIONAL".equalsIgnoreCase(mood) && "EXPERIENCED READER".equalsIgnoreCase(experience)) {
            recommendedTitle = "Thariq Ridzuwan Commando's : His Treasure"; // R6
        } else if ("ENGLISH".equalsIgnoreCase(language) && "PHYSICAL".equalsIgnoreCase(device) && "TEEN".equalsIgnoreCase(age) && "ADVENTUROUS".equalsIgnoreCase(mood) && "NEW READER".equalsIgnoreCase(experience)) {
            recommendedTitle = "Harry Potter and The Sorcerer’s Stone"; // R7
        } else if ("MALAY".equalsIgnoreCase(language) && "E-BOOK".equalsIgnoreCase(device) && "KIDS".equalsIgnoreCase(age) && "HAPPY".equalsIgnoreCase(mood) && "EXPERIENCED READER".equalsIgnoreCase(experience)) {
            recommendedTitle = "Harry Potter and The Sorcerer’s Stone"; // R8
        } else if ("MALAY".equalsIgnoreCase(language) && "PHYSICAL".equalsIgnoreCase(device) && "KIDS".equalsIgnoreCase(age) && "HAPPY".equalsIgnoreCase(mood) && "NEW READER".equalsIgnoreCase(experience)) {
            recommendedTitle = "Puteri Salju dan 7 Orang Kerdil"; // R9
        } else if ("ENGLISH".equalsIgnoreCase(language) && "E-BOOK".equalsIgnoreCase(device) && "TEEN".equalsIgnoreCase(age) && "ADVENTUROUS".equalsIgnoreCase(mood) && "EXPERIENCED READER".equalsIgnoreCase(experience)) {
            recommendedTitle = "Puteri Salju dan 7 Orang Kerdil"; // R10
        } else if ("ENGLISH".equalsIgnoreCase(language) && "E-BOOK".equalsIgnoreCase(device) && "ADULT".equalsIgnoreCase(age) && "ADVENTUROUS".equalsIgnoreCase(mood) && "NEW READER".equalsIgnoreCase(experience)) {
            recommendedTitle = "The Hunger Games"; // R11
        } else if ("MALAY".equalsIgnoreCase(language) && "PHYSICAL".equalsIgnoreCase(device) && "TEEN".equalsIgnoreCase(age) && "HAPPY".equalsIgnoreCase(mood) && "EXPERIENCED READER".equalsIgnoreCase(experience)) {
            recommendedTitle = "The Hunger Games"; // R12
        } else if ("ENGLISH".equalsIgnoreCase(language) && "PHYSICAL".equalsIgnoreCase(device) && "ADULT".equalsIgnoreCase(age) && "ADVENTUROUS".equalsIgnoreCase(mood) && "EXPERIENCED READER".equalsIgnoreCase(experience)) {
            recommendedTitle = "Miss Peregrine’s Home for Peculiar Children"; // R13
        } else if ("MALAY".equalsIgnoreCase(language) && "E-BOOK".equalsIgnoreCase(device) && "KIDS".equalsIgnoreCase(age) && "SAD".equalsIgnoreCase(mood) && "NEW READER".equalsIgnoreCase(experience)) {
            recommendedTitle = "Miss Peregrine’s Home for Peculiar Children"; // R14
        } else if ("MALAY".equalsIgnoreCase(language) && "PHYSICAL".equalsIgnoreCase(device) && "ADULT".equalsIgnoreCase(age) && "ADVENTUROUS".equalsIgnoreCase(mood) && "NEW READER".equalsIgnoreCase(experience)) {
            recommendedTitle = "Garam"; // R15
        } else if ("ENGLISH".equalsIgnoreCase(language) && "E-BOOK".equalsIgnoreCase(device) && "TEEN".equalsIgnoreCase(age) && "SAD".equalsIgnoreCase(mood) && "EXPERIENCED READER".equalsIgnoreCase(experience)) {
            recommendedTitle = "Garam"; // R16
        } else if ("MALAY".equalsIgnoreCase(language) && "PHYSICAL".equalsIgnoreCase(device) && "ADULT".equalsIgnoreCase(age) && "ADVENTUROUS".equalsIgnoreCase(mood) && "EXPERIENCED READER".equalsIgnoreCase(experience)) {
            recommendedTitle = "Lengloi"; // R17
        } else if ("ENGLISH".equalsIgnoreCase(language) && "E-BOOK".equalsIgnoreCase(device) && "TEEN".equalsIgnoreCase(age) && "ADVENTUROUS".equalsIgnoreCase(mood) && "NEW READER".equalsIgnoreCase(experience)) {
            recommendedTitle = "Lengloi"; // R18
        } else if ("ENGLISH".equalsIgnoreCase(language) && "E-BOOK".equalsIgnoreCase(device) && "ADULT".equalsIgnoreCase(age) && "SAD".equalsIgnoreCase(mood) && "NEW READER".equalsIgnoreCase(experience)) {
            recommendedTitle = "Winter Garden"; // R19
        } else if ("MALAY".equalsIgnoreCase(language) && "PHYSICAL".equalsIgnoreCase(device) && "TEEN".equalsIgnoreCase(age) && "EMOTIONAL".equalsIgnoreCase(mood) && "EXPERIENCED READER".equalsIgnoreCase(experience)) {
            recommendedTitle = "Winter Garden"; // R20
        }

        // If a rule was matched, find the full book object from our list
        if (recommendedTitle != null) {
            return BookData.findByTitle(allBooks, recommendedTitle);
        }

        // If no rules matched
        return null;
    }
}