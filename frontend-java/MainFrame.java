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

public class MainFrame extends JFrame {
    private String username;
    private JTabbedPane tabbedPane;
    private JTable booksTable, membersTable, borrowingsTable;
    private DefaultTableModel booksModel, membersModel, borrowingsModel;
    private static final String API_URL = "http://localhost:8080/api";

    public MainFrame(String username) {
        this.username = username;
        
        setTitle("KEVBOOK Library - Dashboard");
        setSize(1200, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Header panel
        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new BorderLayout());
        headerPanel.setBackground(new Color(102, 126, 234));
        headerPanel.setPreferredSize(new Dimension(1200, 80));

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
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton refreshButton = new JButton("🔄 Refresh");
        refreshButton.addActionListener(e -> loadBooks());
        toolbar.add(refreshButton);
        panel.add(toolbar, BorderLayout.NORTH);

        // Books Grid Panel with Cards
        JPanel booksGrid = new JPanel(new GridLayout(0, 5, 15, 15));
        booksGrid.setBackground(Color.WHITE);
        
        JScrollPane scrollPane = new JScrollPane(booksGrid);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createMembersPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Toolbar
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton refreshButton = new JButton("🔄 Refresh");
        refreshButton.addActionListener(e -> loadMembers());
        toolbar.add(refreshButton);
        panel.add(toolbar, BorderLayout.NORTH);

        // Table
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

        // Toolbar
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton refreshButton = new JButton("🔄 Refresh");
        refreshButton.addActionListener(e -> loadBorrowings());
        toolbar.add(refreshButton);
        panel.add(toolbar, BorderLayout.NORTH);

        // Table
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
                
                System.out.println("Books Response Status: " + response.statusCode());
                System.out.println("Books Response Body: " + response.body());
                
                JSONObject responseObj = new JSONObject(response.body());
                JSONArray books = responseObj.getJSONArray("data");

                SwingUtilities.invokeLater(() -> {
                    booksModel.setRowCount(0);
                    for (int i = 0; i < books.length(); i++) {
                        JSONObject book = books.getJSONObject(i);
                        booksModel.addRow(new Object[]{
                
                JSONObject responseObj = new JSONObject(response.body());
                JSONArray books = responseObj.getJSONArray("data");

                SwingUtilities.invokeLater(() -> {
                    // Get books grid panel
                    JPanel mainPanel = (JPanel) tabbedPane.getComponentAt(0);
                    JScrollPane scrollPane = (JScrollPane) mainPanel.getComponent(1);
                    JPanel booksGrid = (JPanel) scrollPane.getViewport().getView();
                    booksGrid.removeAll();
                    
                    for (int i = 0; i < books.length(); i++) {
                        JSONObject book = books.getJSONObject(i);
                        JPanel bookCard = createBookCard(book);
                        booksGrid.add(bookCard);
                    }
                    
                    booksGrid.revalidate();
                    booksGrid.repaint();
                    System.out.println("Loaded " + books.length() + " books");
                });
            } catch (Exception ex) {
                ex.printStackTrace();
                SwingUtilities.invokeLater(() -> {
                    System.err.println("Error loading books: " + ex.getMessage());
                });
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

        // Image panel
        JLabel imageLabel = new JLabel();
        imageLabel.setPreferredSize(new Dimension(150, 200));
        imageLabel.setHorizontalAlignment(JLabel.CENTER);
        imageLabel.setVerticalAlignment(JLabel.CENTER);
        
        String coverUrl = book.optString("coverImage", "");
        if (!coverUrl.isEmpty()) {
            loadImageAsync(coverUrl, imageLabel);
        } else {
            imageLabel.setText("No Image");
            imageLabel.setOpaque(true);
            imageLabel.setBackground(new Color(240, 240, 240));
        }
        
        card.add(imageLabel, BorderLayout.CENTER);

        // Info panel
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setBackground(Color.WHITE);
        
        JLabel titleLabel = new JLabel("<html><b>" + truncateText(book.getString("title"), 25) + "</b></html>");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 12));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel authorLabel = new JLabel(truncateText(book.getString("author"), 25));
        authorLabel.setFont(new Font("Arial", Font.PLAIN, 10));
        authorLabel.setForeground(Color.GRAY);
        authorLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel categoryLabel = new JLabel(book.getString("category"));
        categoryLabel.setFont(new Font("Arial", Font.PLAIN, 10));
        categoryLabel.setForeground(new Color(102, 126, 234));
        categoryLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel stockLabel = new JLabel("Stok: " + book.getInt("available") + "/" + book.getInt("stock"));
        stockLabel.setFont(new Font("Arial", Font.BOLD, 10));
        stockLabel.setForeground(book.getInt("available") > 0 ? new Color(76, 175, 80) : Color.RED);
        stockLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        infoPanel.add(Box.createVerticalStrut(5));
        infoPanel.add(titleLabel);
        infoPanel.add(Box.createVerticalStrut(3));
        infoPanel.add(authorLabel);
        infoPanel.add(Box.createVerticalStrut(3));
        infoPanel.add(categoryLabel);
        infoPanel.add(Box.createVerticalStrut(5));
        infoPanel.add(stockLabel);
        
        card.add(infoPanel, BorderLayout.SOUTH);

        return card;
    }

    private void loadImageAsync(String imageUrl, JLabel imageLabel) {
        new Thread(() -> {
            try {
                URL url = new URL(imageUrl);
                BufferedImage image = ImageIO.read(url);
                if (image != null) {
                    Image scaledImage = image.getScaledInstance(150, 200, Image.SCALE_SMOOTH);
                    SwingUtilities.invokeLater(() -> imageLabel.setIcon(new ImageIcon(scaledImage)));
                } else {
                    SwingUtilities.invokeLater(() -> {
                        imageLabel.setText("No Image");
                        imageLabel.setOpaque(true);
                        imageLabel.setBackground(new Color(240, 240, 240));
                    });
                }
            } catch (Exception e) {
                SwingUtilities.invokeLater(() -> {
                    imageLabel.setText("No Image");
                    imageLabel.setOpaque(true);
                    imageLabel.setBackground(new Color(240, 240, 240));
                });
            }
        }).start();
    }

    private String truncateText(String text, int maxLength) {
        if (text.length() > maxLength) {
            return text.substring(0, maxLength) + "...";
        }
        return text  .build();

                HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
                
                System.out.println("Members Response Status: " + response.statusCode());
                System.out.println("Members Response Body: " + response.body());
                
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
                    System.out.println("Loaded " + members.length() + " members");
                });
            } catch (Exception ex) {
                ex.printStackTrace();
                SwingUtilities.invokeLater(() -> {
                    System.err.println("Error loading members: " + ex.getMessage());
                });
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
                
                System.out.println("Borrowings Response Status: " + response.statusCode());
                System.out.println("Borrowings Response Body: " + response.body());
                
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
                            borrowing.getString("status")
                        });
                    }
                    System.out.println("Loaded " + borrowings.length() + " borrowings");
                });
            } catch (Exception ex) {
                ex.printStackTrace();
                SwingUtilities.invokeLater(() -> {
                    System.err.println("Error loading borrowings: " + ex.getMessage());
                });
            }
        }).start();
    }
}
