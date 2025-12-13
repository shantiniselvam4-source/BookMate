// File: Main.java
package bookmate;

import javax.swing.SwingUtilities;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Book> books = BookData.loadAllBooks();
        RecommendationEngine engine = new RecommendationEngine(books);

        SwingUtilities.invokeLater(() -> {
            // The GUI only needs the engine now, as the engine holds the book list.
            new BookMateGui(engine).setVisible(true);
        });
    }
}