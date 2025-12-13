// File: Book.java
package bookmate;

public class Book {
    private String title;
    private String author;
    private String genre;
    private String language;
    private String device;
    private String ageGroup;
    private String mood;
    private int pages;
    private String pagesCategory;
    private String readingExperience;
    private String synopsis;
    private String purchaseLinks;

    public Book(String title, String author, String genre, String language, String device,
                String ageGroup, String mood, int pages, String readingExperience,
                String synopsis, String purchaseLinks) {
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.language = language;
        this.device = device;
        this.ageGroup = ageGroup;
        this.mood = mood;
        this.pages = pages;
        this.pagesCategory = (pages > 200) ? "ABOVE 200" : "BELOW 200";
        this.readingExperience = readingExperience;
        this.synopsis = synopsis;
        this.purchaseLinks = purchaseLinks;
    }

    // Getters
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getGenre() { return genre; }
    public String getLanguage() { return language; }
    public String getDevice() { return device; }
    public String getAgeGroup() { return ageGroup; }
    public String getMood() { return mood; }
    public int getPages() { return pages; }
    public String getPagesCategory() { return pagesCategory; }
    public String getReadingExperience() { return readingExperience; }
    public String getSynopsis() { return synopsis; }
    public String getPurchaseLinks() { return purchaseLinks; }
}