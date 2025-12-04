import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Stack;

public class AgroScanApp extends JFrame {

    private CardLayout cardLayout;
    private JPanel mainPanel;

    private TanamanData tanamanData;

    // Area input dan info
    private JTextField inputNama;
    private JComboBox<String> comboTanaman;
    private JLabel lblUcapan, lblSoilHealth, lblRekomendasi, lblSaran, lblNamaPengguna; // Tambah label nama pengguna

    // Undo/Redo stacks untuk menyimpan history Tanaman yang terakhir ditampilkan
    private Stack<Tanaman> undoStack = new Stack<>();
    private Stack<Tanaman> redoStack = new Stack<>();

    // Tombol Undo dan Redo
    private JButton btnUndo, btnRedo;

    // Nama pengguna yang diinput di login
    private String userName = "Farmer"; // Default jika tidak diinput

    public AgroScanApp() {
        setTitle("AgroScan - Tracker Pertumbuhan Tanaman");
        setSize(900, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        tanamanData = new TanamanData();

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        getContentPane().add(mainPanel);

        JPanel loginPanel = createLoginPanel();
        JPanel homePanel = createHomePanel();

        mainPanel.add(loginPanel, "LOGIN");
        mainPanel.add(homePanel, "HOME");
        cardLayout.show(mainPanel, "LOGIN");
    }

    private JPanel createLoginPanel() {
        JPanel panel = new JPanel(null);
        panel.setBackground(new Color(197, 224, 211)); // pastel hijau

        JLabel title = new JLabel("Welcome to AgroScan");
        title.setFont(new Font("Segoe UI", Font.BOLD, 32));
        title.setForeground(new Color(34, 85, 34));
        title.setBounds(250, 150, 400, 40);
        panel.add(title);

        // Label dan input nama pengguna
        JLabel lblNama = new JLabel("Nama Pengguna:");
        lblNama.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        lblNama.setBounds(300, 220, 150, 25);
        panel.add(lblNama);

        JTextField tfNamaPengguna = new JTextField();
        tfNamaPengguna.setBounds(300, 250, 300, 35);
        tfNamaPengguna.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        panel.add(tfNamaPengguna);

        JButton btnLogin = new JButton("Login");
        btnLogin.setBounds(350, 320, 200, 50);
        btnLogin.setBackground(new Color(146, 168, 209));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFont(new Font("Segoe UI", Font.BOLD, 18));
        btnLogin.setBorder(BorderFactory.createEmptyBorder());
        btnLogin.setFocusPainted(false);
        btnLogin.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        panel.add(btnLogin);

        btnLogin.addActionListener(e -> {
            String namaInput = tfNamaPengguna.getText().trim();
            if (namaInput.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nama pengguna harus diisi!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            userName = namaInput; // Simpan nama pengguna
            cardLayout.show(mainPanel, "HOME");
            // Update homepage dengan nama baru
            updateHomePage();
        });

        return panel;
    }

    private JPanel createHomePanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout(10, 15));
        panel.setBackground(new Color(240, 230, 250)); // pastel ungu

        // Panel TOP: ucapan + nama pengguna (kotak) + input + pilihan + tombol scan + undo redo
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 20));
        topPanel.setBackground(panel.getBackground());

        lblUcapan = new JLabel("Good morning, " + userName + "!");
        lblUcapan.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblUcapan.setForeground(new Color(85, 60, 100));
        topPanel.add(lblUcapan);

        // Label nama pengguna dalam "kotak" (border dan background pastel)
        lblNamaPengguna = new JLabel("Nama Pengguna: " + userName);
        lblNamaPengguna.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        lblNamaPengguna.setForeground(new Color(95, 70, 110));
        lblNamaPengguna.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 160, 200), 2),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        lblNamaPengguna.setBackground(new Color(220, 210, 240)); // pastel ungu muda
        lblNamaPengguna.setOpaque(true);
        topPanel.add(lblNamaPengguna);

        inputNama = new JTextField(15);
        inputNama.setToolTipText("Masukkan nama tumbuhan");
        inputNama.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        topPanel.add(inputNama);

        comboTanaman = new JComboBox<>();
        for (Tanaman t : tanamanData.getDaftarTanaman()) {
            comboTanaman.addItem(t.getNama());
        }
        comboTanaman.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        topPanel.add(comboTanaman);

        JButton btnScan = new JButton("Scan");
        btnScan.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btnScan.setBackground(new Color(170, 150, 195));
        btnScan.setForeground(Color.WHITE);
        btnScan.setFocusPainted(false);
        topPanel.add(btnScan);

        // Tombol Undo & Redo
        btnUndo = new JButton("Undo");
        btnRedo = new JButton("Redo");
        btnUndo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        btnRedo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        btnUndo.setEnabled(false);
        btnRedo.setEnabled(false);
        topPanel.add(btnUndo);
        topPanel.add(btnRedo);

        panel.add(topPanel, BorderLayout.NORTH);

        // Panel CENTER: info hasil scan
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        infoPanel.setBackground(panel.getBackground());

        lblSoilHealth = new JLabel("Soil Health: -");
        styleInfoLabel(lblSoilHealth);
        infoPanel.add(lblSoilHealth);

        infoPanel.add(Box.createVerticalStrut(20));

        lblRekomendasi = new JLabel("Rekomendasi Pupuk: -");
        styleInfoLabel(lblRekomendasi);
        infoPanel.add(lblRekomendasi);

        infoPanel.add(Box.createVerticalStrut(20));

        lblSaran = new JLabel("<html><body style='width: 600px'>Saran Perawatan: -</body></html>");
        styleInfoLabel(lblSaran);
        infoPanel.add(lblSaran);

        panel.add(infoPanel, BorderLayout.CENTER);

        // Event tombol Scan
        btnScan.addActionListener(e -> {
            String namaInput = inputNama.getText().trim();
            String namaCombo = (String) comboTanaman.getSelectedItem();

            String cariNama = !namaInput.isEmpty() ? namaInput : namaCombo;

            Tanaman t = tanamanData.cariTanaman(cariNama);
            if (t != null) {
                // Simulasi soil health
                double moisture = 30 + Math.random() * 40;
                double ph = 5 + Math.random() * 3;
                double nutrient = 50 + Math.random() * 50;

                lblSoilHealth.setText(String.format("<html>Soil Health - Moisture: %.1f%%, pH: %.1f, Nutrient Score: %.1f%%</html>", moisture, ph, nutrient));
                lblRekomendasi.setText("Rekomendasi Pupuk: " + t.getPupukCocok());
                lblSaran.setText("<html><body style='width: 600px'>Saran Perawatan: " + t.getSaranPerawatan() + "</body></html>");

                undoStack.push(t);
                redoStack.clear();
                updateUndoRedoButtons();
            } else {
                JOptionPane.showMessageDialog(this, "Tanaman tidak ditemukan. Coba ulangi pilih/tulisan.", "Info", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        // Event Undo
        btnUndo.addActionListener(e -> {
            if (!undoStack.isEmpty()) {
                Tanaman last = undoStack.pop();
                redoStack.push(last);
                clearInfoLabels();

                Tanaman peek = undoStack.isEmpty() ? null : undoStack.peek();
                if (peek != null) {
                    tampilkanInfoTanaman(peek);
                }
                updateUndoRedoButtons();
            }
        });

        // Event Redo
        btnRedo.addActionListener(e -> {
            if (!redoStack.isEmpty()) {
                Tanaman redoTanaman = redoStack.pop();
                undoStack.push(redoTanaman);
                tampilkanInfoTanaman(redoTanaman);
                updateUndoRedoButtons();
            }
        });

        return panel;
    }

    private void updateHomePage() {
        // Update label ucapan dan nama pengguna dengan nama baru
        lblUcapan.setText("Good morning, " + userName + "!");
        lblNamaPengguna.setText("Nama Pengguna: " + userName);
    }

    private void tampilkanInfoTanaman(Tanaman t) {
        double moisture = 30 + Math.random() * 40;
        double ph = 5 + Math.random() * 3;
        double nutrient = 50 + Math.random() * 50;

        lblSoilHealth.setText(String.format("<html>Soil Health - Moisture: %.1f%%, pH: %.1f, Nutrient Score: %.1f%%</html>", moisture, ph, nutrient));
        lblRekomendasi.setText("Rekomendasi Pupuk: " + t.getPupukCocok());
        lblSaran.setText("<html><body style='width: 600px'>Saran Perawatan: " + t.getSaranPerawatan() + "</body></html>");
    }

    private void clearInfoLabels() {
        lblSoilHealth.setText("Soil Health: -");
        lblRekomendasi.setText("Rekomendasi Pupuk: -");
        lblSaran.setText("<html><body style='width: 600px'>Saran Perawatan: -</body></html>");
    }

    private void updateUndoRedoButtons() {
        btnUndo.setEnabled(!undoStack.isEmpty());
        btnRedo.setEnabled(!redoStack.isEmpty());
    }

    private void styleInfoLabel(JLabel label) {
        label.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        label.setForeground(new Color(95, 70, 110));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new AgroScanApp().setVisible(true);
        });
    }
}