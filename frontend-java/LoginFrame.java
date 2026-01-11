import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import org.json.JSONObject;

public class LoginFrame extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JLabel statusLabel;
    private static final String API_URL = "http://localhost:8080/api";

    public LoginFrame() {
        setTitle("KEVBOOK Library - Login");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Main panel with gradient background
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                int w = getWidth();
                int h = getHeight();
                Color color1 = new Color(102, 126, 234);
                Color color2 = new Color(118, 75, 162);
                GradientPaint gp = new GradientPaint(0, 0, color1, w, h, color2);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, w, h);
            }
        };
        mainPanel.setLayout(null);

        // Logo panel
        JLabel logoLabel = new JLabel("📚 KEVBOOK LIBRARY", SwingConstants.CENTER);
        logoLabel.setFont(new Font("Arial", Font.BOLD, 24));
        logoLabel.setForeground(Color.WHITE);
        logoLabel.setBounds(50, 20, 350, 40);
        mainPanel.add(logoLabel);

        JLabel subtitleLabel = new JLabel("Library Management System", SwingConstants.CENTER);
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitleLabel.setForeground(Color.WHITE);
        subtitleLabel.setBounds(50, 55, 350, 25);
        mainPanel.add(subtitleLabel);

        // Login form panel
        JPanel formPanel = new JPanel();
        formPanel.setBackground(Color.WHITE);
        formPanel.setBounds(50, 100, 350, 180);
        formPanel.setLayout(null);
        formPanel.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));

        // Username
        JLabel userLabel = new JLabel("Username:");
        userLabel.setFont(new Font("Arial", Font.BOLD, 12));
        userLabel.setBounds(30, 20, 100, 25);
        formPanel.add(userLabel);

        usernameField = new JTextField("rayza");
        usernameField.setBounds(30, 45, 290, 35);
        usernameField.setFont(new Font("Arial", Font.PLAIN, 14));
        usernameField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        formPanel.add(usernameField);

        // Password
        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("Arial", Font.BOLD, 12));
        passLabel.setBounds(30, 85, 100, 25);
        formPanel.add(passLabel);

        passwordField = new JPasswordField("12345");
        passwordField.setBounds(30, 110, 290, 35);
        passwordField.setFont(new Font("Arial", Font.PLAIN, 14));
        passwordField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        formPanel.add(passwordField);

        mainPanel.add(formPanel);

        // Login button
        loginButton = new JButton("LOGIN");
        loginButton.setBounds(100, 290, 250, 40);
        loginButton.setFont(new Font("Arial", Font.BOLD, 14));
        loginButton.setForeground(Color.WHITE);
        loginButton.setBackground(new Color(102, 126, 234));
        loginButton.setFocusPainted(false);
        loginButton.setBorderPainted(false);
        loginButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        loginButton.addActionListener(e -> performLogin());
        mainPanel.add(loginButton);

        // Status label
        statusLabel = new JLabel("", SwingConstants.CENTER);
        statusLabel.setBounds(50, 335, 350, 20);
        statusLabel.setForeground(Color.WHITE);
        statusLabel.setFont(new Font("Arial", Font.BOLD, 12));
        mainPanel.add(statusLabel);

        // Enter key listener
        passwordField.addActionListener(e -> performLogin());

        add(mainPanel);
    }

    private void performLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();

        if (username.isEmpty() || password.isEmpty()) {
            statusLabel.setText("Username dan Password harus diisi!");
            statusLabel.setForeground(Color.RED);
            return;
        }

        loginButton.setEnabled(false);
        loginButton.setText("Loading...");
        statusLabel.setText("Menghubungkan ke server...");
        statusLabel.setForeground(Color.YELLOW);

        // Perform login in background thread
        new Thread(() -> {
            try {
                HttpClient client = HttpClient.newHttpClient();
                
                JSONObject json = new JSONObject();
                json.put("username", username);
                json.put("password", password);

                HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(API_URL + "/auth/login"))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(json.toString()))
                    .build();

                HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
                String responseBody = response.body();
                int statusCode = response.statusCode();
                
                SwingUtilities.invokeLater(() -> {
                    try {
                        if (statusCode == 500) {
                            statusLabel.setText("Server Error! Coba restart backend atau tunggu beberapa saat.");
                            statusLabel.setForeground(Color.RED);
                            loginButton.setEnabled(true);
                            loginButton.setText("LOGIN");
                            System.err.println("Server Error 500. Response: " + responseBody);
                            return;
                        }
                        
                        JSONObject responseJson = new JSONObject(responseBody);
                        
                        if (responseJson.getBoolean("success")) {
                            JSONObject user = responseJson.getJSONObject("user");
                            statusLabel.setText("Login berhasil!");
                            statusLabel.setForeground(Color.GREEN);
                            
                            // Open main application
                            SwingUtilities.invokeLater(() -> {
                                new MainFrameWithImages(user.getString("username")).setVisible(true);
                                dispose();
                            });
                        } else {
                            statusLabel.setText(responseJson.optString("message", "Login gagal!"));
                            statusLabel.setForeground(Color.RED);
                            loginButton.setEnabled(true);
                            loginButton.setText("LOGIN");
                        }
                    } catch (Exception jsonEx) {
                        // Backend mungkin belum siap atau error
                        statusLabel.setText("Backend error! Pastikan backend sudah fully started.");
                        statusLabel.setForeground(Color.RED);
                        loginButton.setEnabled(true);
                        loginButton.setText("LOGIN");
                        System.err.println("Response: " + responseBody);
                        jsonEx.printStackTrace();
                    }
                });
            } catch (Exception ex) {
                SwingUtilities.invokeLater(() -> {
                    statusLabel.setText("Error: " + ex.getMessage());
                    statusLabel.setForeground(Color.RED);
                    loginButton.setEnabled(true);
                    loginButton.setText("LOGIN");
                });
                ex.printStackTrace();
            }
        }).start();
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> {
            new LoginFrame().setVisible(true);
        });
    }
}
