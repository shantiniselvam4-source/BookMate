// File: BookMateGui.java
package bookmate;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;

public class BookMateGui extends JFrame {
    private JComboBox<String> languageBox, deviceBox, ageBox, moodBox, genreBox, pagesBox, experienceBox;
    private JTextArea resultArea;
    private RecommendationEngine engine;

    // --- DEFINISI WARNA & GAYA (COLOR & STYLE DEFINITIONS) ---
    // Anda boleh tukar warna di sini untuk mengubah tema keseluruhan aplikasi
    private static final Color PRIMARY_COLOR = new Color(70, 130, 180); // Biru lembut
    private static final Color BACKGROUND_COLOR = new Color(240, 240, 245); // Kelabu sangat muda
    private static final Color PANEL_BACKGROUND = Color.WHITE; // Latar belakang panel putih
    private static final Color TEXT_COLOR = new Color(50, 50, 50); // Kelabu gelap untuk teks
    private static final Color BORDER_COLOR = new Color(200, 200, 200); // Kelabu untuk border
    private static final Font LABEL_FONT = new Font("SansSerif", Font.BOLD, 12);
    private static final Font RESULT_FONT = new Font("SansSerif", Font.BOLD, 15); // Fon BOLD untuk output


    public BookMateGui(RecommendationEngine engine) {
        this.engine = engine;
        setTitle("BookMate");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 700);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Tetapkan warna latar belakang utama tetingkap
        getContentPane().setBackground(BACKGROUND_COLOR);

        initComponents();
        layoutComponents();
    }

    private void initComponents() {
        String[] languages = {"ENGLISH", "MALAY"};
        String[] devices = {"PHYSICAL", "E-BOOK"};
        String[] ages = {"ADULT", "TEEN", "KIDS"};
        String[] moods = {"SAD", "HAPPY", "ADVENTUROUS", "EMOTIONAL"};
        String[] genres = {"MYSTERY", "HORROR", "ROMANCE", "HISTORICAL", "FANTASY"};
        String[] pages = {"ABOVE 200", "BELOW 200"};
        String[] experiences = {"EXPERIENCED READER", "NEW READER"};

        languageBox = new JComboBox<>(languages);
        deviceBox = new JComboBox<>(devices);
        ageBox = new JComboBox<>(ages);
        moodBox = new JComboBox<>(moods);
        genreBox = new JComboBox<>(genres);
        pagesBox = new JComboBox<>(pages);
        experienceBox = new JComboBox<>(experiences);

        resultArea = new JTextArea();
        resultArea.setEditable(false);
        resultArea.setLineWrap(true);
        resultArea.setWrapStyleWord(true);
        // --- PERUBAHAN FON OUTPUT ---
        resultArea.setFont(RESULT_FONT); // Gunakan fon BOLD yang telah ditakrif
        resultArea.setForeground(TEXT_COLOR); // Tukar warna teks
        resultArea.setBackground(new Color(248, 249, 250)); // Latar belakang yang sedikit berbeza
        resultArea.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
    }

    private void layoutComponents() {
        // North Panel - Welcome Message
        JPanel welcomePanel = new JPanel(new GridLayout(2, 1, 0, 5));
        welcomePanel.setBackground(PANEL_BACKGROUND); // Latar belakang putih
        welcomePanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_COLOR, 1),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        JLabel titleLabel = new JLabel("WELCOME TO BOOKMATE!", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 32));
        titleLabel.setForeground(PRIMARY_COLOR); // Guna warna utama

        JLabel subtitleLabel = new JLabel("Your Intelligence Book MatchMaker", SwingConstants.CENTER);
        subtitleLabel.setFont(new Font("SansSerif", Font.ITALIC, 18));
        subtitleLabel.setForeground(TEXT_COLOR); // Guna warna teks

        welcomePanel.add(titleLabel);
        welcomePanel.add(subtitleLabel);
        add(welcomePanel, BorderLayout.NORTH);

        // Center Panel - User Preferences
        JPanel prefPanel = new JPanel(new GridBagLayout());
        prefPanel.setBackground(PANEL_BACKGROUND); // Latar belakang putih
        // --- GAYA BORDER BARU ---
        TitledBorder prefBorder = BorderFactory.createTitledBorder("USER PREFERENCES");
        prefBorder.setTitleFont(LABEL_FONT);
        prefBorder.setTitleColor(TEXT_COLOR);
        prefBorder.setBorder(BorderFactory.createLineBorder(BORDER_COLOR));
        prefPanel.setBorder(prefBorder);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10); // Tambah sedikit ruang
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0; // Biarkan komponen mengembang

        addPreferenceRow(prefPanel, gbc, 0, "LANGUAGE:", languageBox);
        addPreferenceRow(prefPanel, gbc, 1, "DEVICE:", deviceBox);
        addPreferenceRow(prefPanel, gbc, 2, "AGE:", ageBox);
        addPreferenceRow(prefPanel, gbc, 3, "MODE:", moodBox);
        addPreferenceRow(prefPanel, gbc, 4, "GENRE:", genreBox);
        addPreferenceRow(prefPanel, gbc, 5, "PAGES:", pagesBox);
        addPreferenceRow(prefPanel, gbc, 6, "READING EXPERIENCE:", experienceBox);

        add(prefPanel, BorderLayout.CENTER);

        // South Panel - Button and Results
        JPanel southPanel = new JPanel(new BorderLayout(10, 10));
        southPanel.setBackground(BACKGROUND_COLOR); // Latar belakang utama
        southPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JButton recommendButton = new JButton("READY FOR YOUR PERSONALIZED RECOMMENDATION?");
        recommendButton.setFont(new Font("SansSerif", Font.BOLD, 16));
        recommendButton.setBackground(PRIMARY_COLOR); // Guna warna utama
        recommendButton.setForeground(Color.WHITE);
        recommendButton.setFocusPainted(false);
        recommendButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        recommendButton.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); // Tambah padding

        recommendButton.addActionListener(e -> showRecommendation());
        southPanel.add(recommendButton, BorderLayout.NORTH);

        JScrollPane resultScrollPane = new JScrollPane(resultArea);
        resultScrollPane.setBackground(PANEL_BACKGROUND);
        resultScrollPane.getViewport().setBackground(PANEL_BACKGROUND); // Penting untuk JTextArea
        // --- GAYA BORDER BARU ---
        TitledBorder resultBorder = BorderFactory.createTitledBorder("YOUR RESULT");
        resultBorder.setTitleFont(LABEL_FONT);
        resultBorder.setTitleColor(TEXT_COLOR);
        resultBorder.setBorder(BorderFactory.createLineBorder(BORDER_COLOR));
        resultScrollPane.setBorder(resultBorder);

        southPanel.add(resultScrollPane, BorderLayout.CENTER);
        add(southPanel, BorderLayout.SOUTH);
    }

    private void addPreferenceRow(JPanel parent, GridBagConstraints gbc, int y, String labelText, JComponent component) {
        gbc.gridy = y;
        gbc.gridx = 0;
        gbc.weightx = 0.2; // Label mengambil 20% ruang

        JLabel label = new JLabel(labelText);
        label.setFont(LABEL_FONT); // Jadikan label BOLD
        label.setForeground(TEXT_COLOR);
        parent.add(label, gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.8; // Dropdown mengambil 80% ruang
        parent.add(component, gbc);
    }

    private void showRecommendation() {
        String language = (String) languageBox.getSelectedItem();
        String device = (String) deviceBox.getSelectedItem();
        String age = (String) ageBox.getSelectedItem();
        String mood = (String) moodBox.getSelectedItem();
        String genre = (String) genreBox.getSelectedItem();
        String pages = (String) pagesBox.getSelectedItem();
        String experience = (String) experienceBox.getSelectedItem();

        Book recommendation = engine.recommend(language, device, age, mood, genre, pages, experience);

        if (recommendation != null) {
            String resultText = String.format(
                    "TITLE:\n%s\n\n" +
                            "WHERE YOU CAN GET THIS BOOK:\n%s\n\n" +
                            "SYNOPSIS:\n%s",
                    recommendation.getTitle(),
                    recommendation.getPurchaseLinks(),
                    recommendation.getSynopsis()
            );
            resultArea.setText(resultText);
        } else {
            resultArea.setText("Sorry, no book matches your exact preferences.\n\n" +
                    "Try adjusting your selections for a broader search.");
        }
    }
}