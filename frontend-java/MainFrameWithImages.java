import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.net.URI;
import java.net.URL;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import javax.imageio.ImageIO;
import org.json.JSONArray;
import org.json.JSONObject;

public class MainFrameWithImages extends JFrame {
    private String username;
    private JTabbedPane tabbedPane;
    private JPanel booksGridPanel;
    private JTable membersTable, borrowingsTable;
    private DefaultTableModel membersModel, borrowingsModel;
    private static final String API_URL = "http://localhost:8080/api";

    public MainFrameWithImages(String username) {
        this.username = username;
        
        setTitle("KEVBOOK Library - Dashboard");
        setSize(1400, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Header panel
        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new BorderLayout());
        headerPanel.setBackground(new Color(102, 126, 234));
        headerPanel.setPreferredSize(new Dimension(1400, 80));

        JLabel titleLabel = new JLabel("📚 KEVBOOK LIBRARY SYSTEM");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        headerPanel.add(titleLabel, BorderLayout.WEST);

        JPanel userPanel = new JPanel();
        userPanel.setOpaque(false);
        userPanel.setLayout(new FlowLayout(FlowLayout.RIGHT));
        
        JLabel userLabel = new JLabel("Welcome, " + username + "  ");
        userLabel.setFont(new Font("Arial", Font.BOLD, 14));
        userLabel.setForeground(Color.WHITE);
        userPanel.add(userLabel);

        JButton logoutButton = new JButton("Logout");
        logoutButton.setBackground(Color.WHITE);
        logoutButton.setForeground(new Color(102, 126, 234));
        logoutButton.setFont(new Font("Arial", Font.BOLD, 12));
        logoutButton.setFocusPainted(false);
        logoutButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        logoutButton.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this, 
                "Apakah Anda yakin ingin logout?", 
                "Konfirmasi Logout", 
                JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                new LoginFrame().setVisible(true);
                dispose();
            }
        });
        userPanel.add(logoutButton);
        userPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        headerPanel.add(userPanel, BorderLayout.EAST);

        add(headerPanel, BorderLayout.NORTH);

        // Tabbed pane
        tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Arial", Font.BOLD, 14));

        // Books tab
        tabbedPane.addTab("📚 Daftar Buku", createBooksPanel());
        
        // Members tab
        tabbedPane.addTab("👥 Anggota", createMembersPanel());
        
        // Borrowings tab
        tabbedPane.addTab("📋 Peminjaman", createBorrowingsPanel());

        add(tabbedPane, BorderLayout.CENTER);

        // Footer
        JPanel footerPanel = new JPanel();
        footerPanel.setBackground(new Color(240, 240, 240));
        JLabel footerLabel = new JLabel("KEVBOOK Library Management System v1.0.0");
        footerLabel.setFont(new Font("Arial", Font.PLAIN, 11));
        footerPanel.add(footerLabel);
        add(footerPanel, BorderLayout.SOUTH);

        // Load data
        loadBooks();
        loadMembers();
        loadBorrowings();
    }

    private JPanel createBooksPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Toolbar
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        toolbar.setBackground(Color.WHITE);
        
        JButton addButton = new JButton("+ TAMBAH BUKU BARU");
        addButton.setFont(new Font("Arial", Font.BOLD, 16));
        addButton.setBackground(new Color(46, 125, 50));
        addButton.setForeground(Color.WHITE);
        addButton.setOpaque(true);
        addButton.setContentAreaFilled(true);
        addButton.setBorderPainted(false);
        addButton.setFocusPainted(false);
        addButton.setPreferredSize(new Dimension(220, 45));
        addButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        addButton.addActionListener(e -> showAddBookDialog());
        toolbar.add(addButton);
        
        JButton refreshButton = new JButton("REFRESH");
        refreshButton.setFont(new Font("Arial", Font.BOLD, 16));
        refreshButton.setBackground(new Color(100, 100, 100));
        refreshButton.setForeground(Color.WHITE);
        refreshButton.setOpaque(true);
        refreshButton.setContentAreaFilled(true);
        refreshButton.setBorderPainted(false);
        refreshButton.setFocusPainted(false);
        refreshButton.setPreferredSize(new Dimension(120, 45));
        refreshButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        refreshButton.addActionListener(e -> loadBooks());
        toolbar.add(refreshButton);
        panel.add(toolbar, BorderLayout.NORTH);

        // Books Grid Panel
        booksGridPanel = new JPanel(new GridLayout(0, 5, 15, 15));
        booksGridPanel.setBackground(Color.WHITE);
        
        JScrollPane scrollPane = new JScrollPane(booksGridPanel);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createMembersPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        toolbar.setBackground(Color.WHITE);
        
        JButton addButton = new JButton("+ TAMBAH ANGGOTA");
        addButton.setFont(new Font("Arial", Font.BOLD, 16));
        addButton.setBackground(new Color(25, 118, 210));
        addButton.setForeground(Color.WHITE);
        addButton.setOpaque(true);
        addButton.setContentAreaFilled(true);
        addButton.setBorderPainted(false);
        addButton.setFocusPainted(false);
        addButton.setPreferredSize(new Dimension(220, 45));
        addButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        addButton.addActionListener(e -> showAddMemberDialog());
        toolbar.add(addButton);
        
        JButton refreshButton = new JButton("REFRESH");
        refreshButton.setFont(new Font("Arial", Font.BOLD, 16));
        refreshButton.setBackground(new Color(100, 100, 100));
        refreshButton.setForeground(Color.WHITE);
        refreshButton.setOpaque(true);
        refreshButton.setContentAreaFilled(true);
        refreshButton.setBorderPainted(false);
        refreshButton.setFocusPainted(false);
        refreshButton.setPreferredSize(new Dimension(120, 45));
        refreshButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        refreshButton.addActionListener(e -> loadMembers());
        toolbar.add(refreshButton);
        panel.add(toolbar, BorderLayout.NORTH);

        String[] columns = {"ID", "Member ID", "Nama", "Email", "Telepon", "Alamat", "Status"};
        membersModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        membersTable = new JTable(membersModel);
        membersTable.setFont(new Font("Arial", Font.PLAIN, 12));
        membersTable.setRowHeight(25);
        membersTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        membersTable.getTableHeader().setBackground(new Color(102, 126, 234));
        membersTable.getTableHeader().setForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(membersTable);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createBorrowingsPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        toolbar.setBackground(Color.WHITE);
        
        JButton addButton = new JButton("+ PINJAM BUKU");
        addButton.setFont(new Font("Arial", Font.BOLD, 16));
        addButton.setBackground(new Color(230, 81, 0));
        addButton.setForeground(Color.WHITE);
        addButton.setOpaque(true);
        addButton.setContentAreaFilled(true);
        addButton.setBorderPainted(false);
        addButton.setFocusPainted(false);
        addButton.setPreferredSize(new Dimension(200, 45));
        addButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        addButton.addActionListener(e -> showAddBorrowingDialog());
        toolbar.add(addButton);
        
        JButton refreshButton = new JButton("REFRESH");
        refreshButton.setFont(new Font("Arial", Font.BOLD, 16));
        refreshButton.setBackground(new Color(100, 100, 100));
        refreshButton.setForeground(Color.WHITE);
        refreshButton.setOpaque(true);
        refreshButton.setContentAreaFilled(true);
        refreshButton.setBorderPainted(false);
        refreshButton.setFocusPainted(false);
        refreshButton.setPreferredSize(new Dimension(120, 45));
        refreshButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        refreshButton.addActionListener(e -> loadBorrowings());
        toolbar.add(refreshButton);
        panel.add(toolbar, BorderLayout.NORTH);

        String[] columns = {"ID", "Buku", "Peminjam", "Tgl Pinjam", "Tgl Kembali", "Tgl Dikembalikan", "Status"};
        borrowingsModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        borrowingsTable = new JTable(borrowingsModel);
        borrowingsTable.setFont(new Font("Arial", Font.PLAIN, 12));
        borrowingsTable.setRowHeight(25);
        borrowingsTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        borrowingsTable.getTableHeader().setBackground(new Color(102, 126, 234));
        borrowingsTable.getTableHeader().setForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(borrowingsTable);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private void loadBooks() {
        new Thread(() -> {
            try {
                HttpClient client = HttpClient.newHttpClient();
                HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(API_URL + "/books"))
                    .GET()
                    .build();

                HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
                
                JSONObject responseObj = new JSONObject(response.body());
                JSONArray books = responseObj.getJSONArray("data");

                SwingUtilities.invokeLater(() -> {
                    booksGridPanel.removeAll();
                    
                    for (int i = 0; i < books.length(); i++) {
                        JSONObject book = books.getJSONObject(i);
                        JPanel bookCard = createBookCard(book);
                        booksGridPanel.add(bookCard);
                    }
                    
                    booksGridPanel.revalidate();
                    booksGridPanel.repaint();
                    System.out.println("Loaded " + books.length() + " books with images");
                });
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }).start();
    }

    private JPanel createBookCard(JSONObject book) {
        JPanel card = new JPanel();
        card.setLayout(new BorderLayout(5, 5));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        card.setPreferredSize(new Dimension(200, 350));

        // Image panel
        JLabel imageLabel = new JLabel();
        imageLabel.setPreferredSize(new Dimension(180, 240));
        imageLabel.setHorizontalAlignment(JLabel.CENTER);
        imageLabel.setVerticalAlignment(JLabel.CENTER);
        imageLabel.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220), 1));
        
        String coverUrl = book.optString("coverImage", "");
        if (!coverUrl.isEmpty()) {
            loadImageAsync(coverUrl, imageLabel);
        } else {
            imageLabel.setText("<html><center>📚<br>No Image</center></html>");
            imageLabel.setOpaque(true);
            imageLabel.setBackground(new Color(245, 245, 245));
        }
        
        card.add(imageLabel, BorderLayout.CENTER);

        // Info panel
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setBackground(Color.WHITE);
        
        JLabel titleLabel = new JLabel("<html><center><b>" + truncateText(book.getString("title"), 30) + "</b></center></html>");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 11));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel authorLabel = new JLabel("<html><center>" + truncateText(book.getString("author"), 28) + "</center></html>");
        authorLabel.setFont(new Font("Arial", Font.PLAIN, 10));
        authorLabel.setForeground(Color.GRAY);
        authorLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel categoryLabel = new JLabel(book.getString("category"));
        categoryLabel.setFont(new Font("Arial", Font.PLAIN, 9));
        categoryLabel.setForeground(new Color(102, 126, 234));
        categoryLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel stockLabel = new JLabel("Stok: " + book.getInt("available") + "/" + book.getInt("stock"));
        stockLabel.setFont(new Font("Arial", Font.BOLD, 10));
        stockLabel.setForeground(book.getInt("available") > 0 ? new Color(76, 175, 80) : Color.RED);
        stockLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        infoPanel.add(Box.createVerticalStrut(8));
        infoPanel.add(titleLabel);
        infoPanel.add(Box.createVerticalStrut(3));
        infoPanel.add(authorLabel);
        infoPanel.add(Box.createVerticalStrut(3));
        infoPanel.add(categoryLabel);
        infoPanel.add(Box.createVerticalStrut(5));
        infoPanel.add(stockLabel);
        infoPanel.add(Box.createVerticalStrut(5));
        
        card.add(infoPanel, BorderLayout.SOUTH);

        // Add hover effect
        card.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                card.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(102, 126, 234), 2),
                    BorderFactory.createEmptyBorder(9, 9, 9, 9)
                ));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                card.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                    BorderFactory.createEmptyBorder(10, 10, 10, 10)
                ));
            }
        });

        return card;
    }

    private void loadImageAsync(String imageUrl, JLabel imageLabel) {
        new Thread(() -> {
            try {
                URL url = new URL(imageUrl);
                BufferedImage image = ImageIO.read(url);
                if (image != null) {
                    Image scaledImage = image.getScaledInstance(180, 240, Image.SCALE_SMOOTH);
                    SwingUtilities.invokeLater(() -> imageLabel.setIcon(new ImageIcon(scaledImage)));
                } else {
                    setNoImagePlaceholder(imageLabel);
                }
            } catch (Exception e) {
                setNoImagePlaceholder(imageLabel);
            }
        }).start();
    }

    private void setNoImagePlaceholder(JLabel imageLabel) {
        SwingUtilities.invokeLater(() -> {
            imageLabel.setText("<html><center>📚<br>No Image</center></html>");
            imageLabel.setOpaque(true);
            imageLabel.setBackground(new Color(245, 245, 245));
            imageLabel.setFont(new Font("Arial", Font.PLAIN, 24));
        });
    }

    private String truncateText(String text, int maxLength) {
        if (text.length() > maxLength) {
            return text.substring(0, maxLength) + "...";
        }
        return text;
    }

    private void loadMembers() {
        new Thread(() -> {
            try {
                HttpClient client = HttpClient.newHttpClient();
                HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(API_URL + "/members"))
                    .GET()
                    .build();

                HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
                
                JSONObject responseObj = new JSONObject(response.body());
                JSONArray members = responseObj.getJSONArray("data");

                SwingUtilities.invokeLater(() -> {
                    membersModel.setRowCount(0);
                    for (int i = 0; i < members.length(); i++) {
                        JSONObject member = members.getJSONObject(i);
                        membersModel.addRow(new Object[]{
                            member.getInt("id"),
                            member.optString("memberId", "-"),
                            member.getString("name"),
                            member.getString("email"),
                            member.getString("phone"),
                            member.optString("address", "-"),
                            member.getBoolean("active") ? "Aktif" : "Tidak Aktif"
                        });
                    }
                });
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }).start();
    }

    private void loadBorrowings() {
        new Thread(() -> {
            try {
                HttpClient client = HttpClient.newHttpClient();
                HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(API_URL + "/borrowings"))
                    .GET()
                    .build();

                HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
                
                JSONObject responseObj = new JSONObject(response.body());
                JSONArray borrowings = responseObj.getJSONArray("data");

                SwingUtilities.invokeLater(() -> {
                    borrowingsModel.setRowCount(0);
                    for (int i = 0; i < borrowings.length(); i++) {
                        JSONObject borrowing = borrowings.getJSONObject(i);
                        JSONObject book = borrowing.getJSONObject("book");
                        JSONObject member = borrowing.getJSONObject("member");
                        
                        borrowingsModel.addRow(new Object[]{
                            borrowing.getInt("id"),
                            book.getString("title"),
                            member.getString("name"),
                            borrowing.getString("borrowDate"),
                            borrowing.getString("dueDate"),
                            borrowing.optString("returnDate", "-"),
                            borrowing.optBoolean("returned", false) ? "Dikembalikan" : "Dipinjam"
                        });
                    }
                });
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }).start();
    }

    // Dialog untuk tambah buku
    private void showAddBookDialog() {
        JDialog dialog = new JDialog(this, "Tambah Buku Baru", true);
        dialog.setSize(500, 650);
        dialog.setLocationRelativeTo(this);
        
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JTextField titleField = createFormField(panel, "Judul Buku:");
        JTextField authorField = createFormField(panel, "Penulis:");
        JTextField isbnField = createFormField(panel, "ISBN:");
        JTextField publisherField = createFormField(panel, "Penerbit:");
        JTextField yearField = createFormField(panel, "Tahun Terbit:");
        JTextField categoryField = createFormField(panel, "Kategori:");
        JTextField pagesField = createFormField(panel, "Jumlah Halaman:");
        JTextField languageField = createFormField(panel, "Bahasa:");
        JTextField stockField = createFormField(panel, "Stok:");
        JTextField imageUrlField = createFormField(panel, "URL Gambar Cover:");
        
        JLabel descLabel = new JLabel("Deskripsi:");
        panel.add(descLabel);
        JTextArea descArea = new JTextArea(4, 20);
        descArea.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        descArea.setLineWrap(true);
        descArea.setWrapStyleWord(true);
        JScrollPane descScroll = new JScrollPane(descArea);
        panel.add(descScroll);
        panel.add(Box.createVerticalStrut(10));
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton saveButton = new JButton("Simpan");
        saveButton.setBackground(new Color(76, 175, 80));
        saveButton.setForeground(Color.WHITE);
        saveButton.addActionListener(e -> {
            if (titleField.getText().trim().isEmpty() || authorField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Judul dan Penulis harus diisi!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            try {
                int stock = Integer.parseInt(stockField.getText().trim());
                int year = Integer.parseInt(yearField.getText().trim());
                int pages = Integer.parseInt(pagesField.getText().trim());
                
                JSONObject book = new JSONObject();
                book.put("title", titleField.getText().trim());
                book.put("author", authorField.getText().trim());
                book.put("isbn", isbnField.getText().trim());
                book.put("publisher", publisherField.getText().trim());
                book.put("publishYear", year);
                book.put("category", categoryField.getText().trim());
                book.put("pages", pages);
                book.put("language", languageField.getText().trim());
                book.put("stock", stock);
                book.put("available", stock); // Set available sama dengan stock
                book.put("coverImage", imageUrlField.getText().trim());
                book.put("description", descArea.getText().trim());
                
                saveBook(book, dialog);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Tahun Terbit, Jumlah Halaman, dan Stok harus berupa angka!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        JButton cancelButton = new JButton("Batal");
        cancelButton.addActionListener(e -> dialog.dispose());
        
        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);
        panel.add(buttonPanel);
        
        dialog.add(new JScrollPane(panel));
        dialog.setVisible(true);
    }
    
    private JTextField createFormField(JPanel panel, String label) {
        JLabel jLabel = new JLabel(label);
        panel.add(jLabel);
        JTextField field = new JTextField();
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        panel.add(field);
        panel.add(Box.createVerticalStrut(10));
        return field;
    }
    
    private void saveBook(JSONObject book, JDialog dialog) {
        new Thread(() -> {
            try {
                HttpClient client = HttpClient.newHttpClient();
                HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(API_URL + "/books"))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(book.toString()))
                    .build();

                HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
                String responseBody = response.body();
                
                SwingUtilities.invokeLater(() -> {
                    if (response.statusCode() == 200 || response.statusCode() == 201) {
                        JOptionPane.showMessageDialog(dialog, "Buku berhasil ditambahkan!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
                        dialog.dispose();
                        loadBooks();
                    } else {
                        // Parse error message from backend
                        String errorMsg = "Gagal menambahkan buku!";
                        try {
                            JSONObject errorObj = new JSONObject(responseBody);
                            if (errorObj.has("message")) {
                                errorMsg = errorObj.getString("message");
                            }
                        } catch (Exception e) {
                            errorMsg = "Gagal menambahkan buku! Status: " + response.statusCode();
                        }
                        JOptionPane.showMessageDialog(dialog, errorMsg, "Error", JOptionPane.ERROR_MESSAGE);
                    }
                });
            } catch (Exception ex) {
                SwingUtilities.invokeLater(() -> {
                    String errorMsg = "Error: " + ex.getMessage();
                    if (ex.getMessage().contains("Connection refused")) {
                        errorMsg = "Backend server tidak berjalan! Pastikan backend sudah dijalankan.";
                    }
                    JOptionPane.showMessageDialog(dialog, errorMsg, "Error", JOptionPane.ERROR_MESSAGE);
                });
            }
        }).start();
    }

    // Dialog untuk tambah anggota
    private void showAddMemberDialog() {
        JDialog dialog = new JDialog(this, "Tambah Anggota Baru", true);
        dialog.setSize(450, 400);
        dialog.setLocationRelativeTo(this);
        
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JTextField nameField = createFormField(panel, "Nama Lengkap:");
        JTextField emailField = createFormField(panel, "Email:");
        JTextField phoneField = createFormField(panel, "No. Telepon:");
        
        JLabel addressLabel = new JLabel("Alamat:");
        panel.add(addressLabel);
        JTextArea addressArea = new JTextArea(3, 20);
        addressArea.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        addressArea.setLineWrap(true);
        addressArea.setWrapStyleWord(true);
        JScrollPane addressScroll = new JScrollPane(addressArea);
        panel.add(addressScroll);
        panel.add(Box.createVerticalStrut(10));
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton saveButton = new JButton("Simpan");
        saveButton.setBackground(new Color(33, 150, 243));
        saveButton.setForeground(Color.WHITE);
        saveButton.addActionListener(e -> {
            if (nameField.getText().trim().isEmpty() || emailField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Nama dan Email harus diisi!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            JSONObject member = new JSONObject();
            member.put("name", nameField.getText().trim());
            member.put("email", emailField.getText().trim());
            member.put("phone", phoneField.getText().trim());
            member.put("address", addressArea.getText().trim());
            
            saveMember(member, dialog);
        });
        
        JButton cancelButton = new JButton("Batal");
        cancelButton.addActionListener(e -> dialog.dispose());
        
        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);
        panel.add(buttonPanel);
        
        dialog.add(panel);
        dialog.setVisible(true);
    }
    
    private void saveMember(JSONObject member, JDialog dialog) {
        new Thread(() -> {
            try {
                System.out.println("Sending member data: " + member.toString());
                HttpClient client = HttpClient.newHttpClient();
                HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(API_URL + "/members"))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(member.toString()))
                    .build();

                HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
                String responseBody = response.body();
                System.out.println("Member response [" + response.statusCode() + "]: " + responseBody);
                
                SwingUtilities.invokeLater(() -> {
                    if (response.statusCode() == 200 || response.statusCode() == 201) {
                        JOptionPane.showMessageDialog(dialog, "Anggota berhasil ditambahkan!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
                        dialog.dispose();
                        loadMembers();
                    } else {
                        String errorMsg = "Gagal menambahkan anggota! Status: " + response.statusCode();
                        try {
                            JSONObject errorObj = new JSONObject(responseBody);
                            if (errorObj.has("message")) {
                                errorMsg = errorObj.getString("message");
                            }
                        } catch (Exception e) {}
                        JOptionPane.showMessageDialog(dialog, errorMsg, "Error", JOptionPane.ERROR_MESSAGE);
                    }
                });
            } catch (Exception ex) {
                ex.printStackTrace();
                SwingUtilities.invokeLater(() -> {
                    JOptionPane.showMessageDialog(dialog, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                });
            }
        }).start();
    }

    // Dialog untuk tambah peminjaman
    private void showAddBorrowingDialog() {
        JDialog dialog = new JDialog(this, "Pinjam Buku", true);
        dialog.setSize(450, 300);
        dialog.setLocationRelativeTo(this);
        
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Load members and books
        JLabel memberLabel = new JLabel("Pilih Anggota:");
        panel.add(memberLabel);
        JComboBox<String> memberCombo = new JComboBox<>();
        memberCombo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        panel.add(memberCombo);
        panel.add(Box.createVerticalStrut(15));
        
        JLabel bookLabel = new JLabel("Pilih Buku:");
        panel.add(bookLabel);
        JComboBox<String> bookCombo = new JComboBox<>();
        bookCombo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        panel.add(bookCombo);
        panel.add(Box.createVerticalStrut(20));
        
        // Load data in background
        new Thread(() -> {
            try {
                HttpClient client = HttpClient.newHttpClient();
                
                // Load members
                HttpRequest memberRequest = HttpRequest.newBuilder()
                    .uri(URI.create(API_URL + "/members"))
                    .GET()
                    .build();
                HttpResponse<String> memberResponse = client.send(memberRequest, HttpResponse.BodyHandlers.ofString());
                JSONObject memberObj = new JSONObject(memberResponse.body());
                JSONArray members = memberObj.getJSONArray("data");
                
                // Load books
                HttpRequest bookRequest = HttpRequest.newBuilder()
                    .uri(URI.create(API_URL + "/books"))
                    .GET()
                    .build();
                HttpResponse<String> bookResponse = client.send(bookRequest, HttpResponse.BodyHandlers.ofString());
                JSONObject bookObj = new JSONObject(bookResponse.body());
                JSONArray books = bookObj.getJSONArray("data");
                
                SwingUtilities.invokeLater(() -> {
                    for (int i = 0; i < members.length(); i++) {
                        JSONObject member = members.getJSONObject(i);
                        memberCombo.addItem(member.getInt("id") + " - " + member.getString("name"));
                    }
                    
                    for (int i = 0; i < books.length(); i++) {
                        JSONObject book = books.getJSONObject(i);
                        if (book.getInt("available") > 0) {
                            bookCombo.addItem(book.getInt("id") + " - " + book.getString("title") + " (Tersedia: " + book.getInt("available") + ")");
                        }
                    }
                });
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }).start();
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton saveButton = new JButton("Pinjam");
        saveButton.setBackground(new Color(255, 152, 0));
        saveButton.setForeground(Color.WHITE);
        saveButton.addActionListener(e -> {
            if (memberCombo.getSelectedIndex() == -1 || bookCombo.getSelectedIndex() == -1) {
                JOptionPane.showMessageDialog(dialog, "Pilih anggota dan buku!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            String memberText = (String) memberCombo.getSelectedItem();
            String bookText = (String) bookCombo.getSelectedItem();
            
            int memberId = Integer.parseInt(memberText.split(" - ")[0]);
            int bookId = Integer.parseInt(bookText.split(" - ")[0]);
            
            JSONObject borrowing = new JSONObject();
            borrowing.put("memberId", memberId);
            borrowing.put("bookId", bookId);
            
            saveBorrowing(borrowing, dialog);
        });
        
        JButton cancelButton = new JButton("Batal");
        cancelButton.addActionListener(e -> dialog.dispose());
        
        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);
        panel.add(buttonPanel);
        
        dialog.add(panel);
        dialog.setVisible(true);
    }
    
    private void saveBorrowing(JSONObject borrowing, JDialog dialog) {
        new Thread(() -> {
            try {
                System.out.println("Sending borrowing data: " + borrowing.toString());
                HttpClient client = HttpClient.newHttpClient();
                HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(API_URL + "/borrowings"))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(borrowing.toString()))
                    .build();

                HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
                String responseBody = response.body();
                System.out.println("Borrowing response [" + response.statusCode() + "]: " + responseBody);
                
                SwingUtilities.invokeLater(() -> {
                    if (response.statusCode() == 200 || response.statusCode() == 201) {
                        JOptionPane.showMessageDialog(dialog, "Buku berhasil dipinjam!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
                        dialog.dispose();
                        loadBorrowings();
                        loadBooks(); // Refresh books to update stock
                    } else {
                        String errorMsg = "Gagal meminjam buku! Status: " + response.statusCode();
                        try {
                            JSONObject errorObj = new JSONObject(responseBody);
                            errorMsg = errorObj.optString("message", "Gagal meminjam buku!");
                        } catch (Exception e) {}
                        JOptionPane.showMessageDialog(dialog, errorMsg, "Error", JOptionPane.ERROR_MESSAGE);
                    }
                });
            } catch (Exception ex) {
                ex.printStackTrace();
                SwingUtilities.invokeLater(() -> {
                    JOptionPane.showMessageDialog(dialog, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                });
            }
        }).start();
    }
}
