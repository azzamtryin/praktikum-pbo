import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class MahasiswaAppGUI extends JFrame {
    private JTextField txtNim, txtNama, txtIpk, txtCari;
    private JComboBox<String> cmbProdi;
    private JTable table;
    private DefaultTableModel tableModel;

    private List<Mahasiswa> daftarMahasiswa; // Collections
    private final MahasiswaCSVManager csvManager;

    public MahasiswaAppGUI() {
        csvManager = new MahasiswaCSVManager();
        daftarMahasiswa = new ArrayList<>();

        setTitle("Manajemen Data Mahasiswa - CRUD & CSV");
        setSize(800, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        initUI();
        muatDataAwal();
    }

    private void initUI() {
        // --- PANEL INPUT (KIRI) ---
        JPanel panelForm = new JPanel(new GridBagLayout());
        panelForm.setBorder(BorderFactory.createTitledBorder("Form Data Mahasiswa"));
        panelForm.setPreferredSize(new Dimension(300, 0));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtNim = new JTextField();
        txtNama = new JTextField();
        cmbProdi = new JComboBox<>(new String[]{
            "Informatika", "Sains Data"
        });
        txtIpk = new JTextField();

        gbc.gridx = 0; gbc.gridy = 0; panelForm.add(new JLabel("NIM:"), gbc);
        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 1.0; panelForm.add(txtNim, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0; panelForm.add(new JLabel("Nama:"), gbc);
        gbc.gridx = 1; gbc.gridy = 1; gbc.weightx = 1.0; panelForm.add(txtNama, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0; panelForm.add(new JLabel("Prodi:"), gbc);
        gbc.gridx = 1; gbc.gridy = 2; gbc.weightx = 1.0; panelForm.add(cmbProdi, gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0; panelForm.add(new JLabel("IPK (0.0 - 4.0):"), gbc);
        gbc.gridx = 1; gbc.gridy = 3; gbc.weightx = 1.0; panelForm.add(txtIpk, gbc);

        // Panel Tombol CRUD
        JPanel panelTombol = new JPanel(new GridLayout(2, 2, 6, 6));
        JButton btnTambah = new JButton("Tambah");
        JButton btnUpdate = new JButton("Update");
        JButton btnHapus = new JButton("Hapus");
        JButton btnClear = new JButton("Bersihkan");

        panelTombol.add(btnTambah);
        panelTombol.add(btnUpdate);
        panelTombol.add(btnHapus);
        panelTombol.add(btnClear);

        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        gbc.insets = new Insets(15, 6, 6, 6);
        panelForm.add(panelTombol, gbc);

        // --- PANEL TABEL & PENCARIAN (KANAN) ---
        JPanel panelKanan = new JPanel(new BorderLayout(5, 5));
        panelKanan.setBorder(BorderFactory.createTitledBorder("Daftar Mahasiswa (Tersimpan di CSV)"));

        JPanel panelCari = new JPanel(new BorderLayout(5, 5));
        txtCari = new JTextField();
        JButton btnCari = new JButton("Cari Nama / NIM");
        JButton btnResetCari = new JButton("Tampilkan Semua");
        JPanel panelBtnCari = new JPanel(new FlowLayout(FlowLayout.RIGHT, 4, 0));
        panelBtnCari.add(btnCari);
        panelBtnCari.add(btnResetCari);

        panelCari.add(new JLabel("Pencarian: "), BorderLayout.WEST);
        panelCari.add(txtCari, BorderLayout.CENTER);
        panelCari.add(panelBtnCari, BorderLayout.EAST);

        String[] kolom = {"NIM", "Nama", "Program Studi", "IPK"};
        tableModel = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setRowHeight(24);
        JScrollPane scrollPane = new JScrollPane(table);

        panelKanan.add(panelCari, BorderLayout.NORTH);
        panelKanan.add(scrollPane, BorderLayout.CENTER);

        add(panelForm, BorderLayout.WEST);
        add(panelKanan, BorderLayout.CENTER);

        // --- EVENT LISTENERS ---
        btnTambah.addActionListener(e -> tambahData());
        btnUpdate.addActionListener(e -> updateData());
        btnHapus.addActionListener(e -> hapusData());
        btnClear.addActionListener(e -> bersihkanForm());
        btnCari.addActionListener(e -> cariData());
        btnResetCari.addActionListener(e -> {
            txtCari.setText("");
            refreshTabel(daftarMahasiswa);
        });

        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                if (row != -1) {
                    txtNim.setText(tableModel.getValueAt(row, 0).toString());
                    txtNim.setEditable(false);
                    txtNama.setText(tableModel.getValueAt(row, 1).toString());
                    cmbProdi.setSelectedItem(tableModel.getValueAt(row, 2).toString());
                    txtIpk.setText(tableModel.getValueAt(row, 3).toString());
                }
            }
        });
    }

    private void muatDataAwal() {
        try {
            daftarMahasiswa = csvManager.loadFromCSV();
            refreshTabel(daftarMahasiswa);
        } catch (IOException | NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                "Gagal membaca file CSV: " + ex.getMessage(),
                "Error File I/O", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void simpanKeCSV() {
        try {
            csvManager.saveToCSV(daftarMahasiswa);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this,
                "Gagal menyimpan ke file CSV: " + ex.getMessage(),
                "Error File I/O", JOptionPane.ERROR_MESSAGE);
        }
    }

    private Mahasiswa validasiInput() throws IllegalArgumentException {
        String nim = txtNim.getText().trim().toUpperCase();
        String nama = txtNama.getText().trim();
        String prodi = cmbProdi.getSelectedItem().toString();
        String ipkStr = txtIpk.getText().trim();

        if (nim.isEmpty() || nama.isEmpty() || ipkStr.isEmpty()) {
            throw new IllegalArgumentException("Semua field (NIM, Nama, IPK) wajib diisi!");
        }
        if (nim.contains(",") || nama.contains(",")) {
            throw new IllegalArgumentException("Input tidak boleh mengandung karakter koma (,)!");
        }

        double ipk;
        try {
            ipk = Double.parseDouble(ipkStr);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("IPK harus berupa angka desimal (contoh: 3.75)!");
        }

        if (ipk < 0.0 || ipk > 4.0) {
            throw new IllegalArgumentException("IPK harus berada di rentang 0.00 sampai 4.00!");
        }

        return new Mahasiswa(nim, nama, prodi, ipk);
    }

    private void tambahData() {
        try {
            Mahasiswa baru = validasiInput();

            for (Mahasiswa m : daftarMahasiswa) {
                if (m.getNim().equalsIgnoreCase(baru.getNim())) {
                    throw new IllegalArgumentException("NIM " + baru.getNim() + " sudah terdaftar!");
                }
            }

            daftarMahasiswa.add(baru);
            simpanKeCSV();
            refreshTabel(daftarMahasiswa);
            bersihkanForm();
            JOptionPane.showMessageDialog(this, "Data berhasil ditambahkan & disimpan ke CSV!");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Validasi Input", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void updateData() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Pilih baris data pada tabel yang ingin diupdate!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            Mahasiswa updated = validasiInput();
            for (Mahasiswa m : daftarMahasiswa) {
                if (m.getNim().equals(updated.getNim())) {
                    m.setNama(updated.getNama());
                    m.setProdi(updated.getProdi());
                    m.setIpk(updated.getIpk());
                    break;
                }
            }

            simpanKeCSV();
            refreshTabel(daftarMahasiswa);
            bersihkanForm();
            JOptionPane.showMessageDialog(this, "Data berhasil diperbarui!");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Validasi Input", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void hapusData() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Pilih baris data pada tabel yang ingin dihapus!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String nimTarget = tableModel.getValueAt(selectedRow, 0).toString();
        int konfirmasi = JOptionPane.showConfirmDialog(this,
            "Yakin ingin menghapus mahasiswa dengan NIM " + nimTarget + "?",
            "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);

        if (konfirmasi == JOptionPane.YES_OPTION) {
            daftarMahasiswa.removeIf(m -> m.getNim().equals(nimTarget));
            simpanKeCSV();
            refreshTabel(daftarMahasiswa);
            bersihkanForm();
            JOptionPane.showMessageDialog(this, "Data berhasil dihapus!");
        }
    }

    private void cariData() {
        String keyword = txtCari.getText().trim().toLowerCase();
        if (keyword.isEmpty()) {
            refreshTabel(daftarMahasiswa);
            return;
        }

        List<Mahasiswa> hasilCari = new ArrayList<>();
        for (Mahasiswa m : daftarMahasiswa) {
            if (m.getNim().toLowerCase().contains(keyword) || m.getNama().toLowerCase().contains(keyword)) {
                hasilCari.add(m);
            }
        }
        refreshTabel(hasilCari);
    }

    private void refreshTabel(List<Mahasiswa> data) {
        tableModel.setRowCount(0);
        for (Mahasiswa m : data) {
            tableModel.addRow(new Object[]{
                m.getNim(), m.getNama(), m.getProdi(), String.format("%.2f", m.getIpk())
            });
        }
    }

    private void bersihkanForm() {
        txtNim.setText("");
        txtNim.setEditable(true);
        txtNama.setText("");
        cmbProdi.setSelectedIndex(0);
        txtIpk.setText("");
        table.clearSelection();
    }
}