import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class AppViewGUI {

    // DAO
    private HeroDAO heroDAO = new HeroDAO();

    // Komponen Input
    private JTextField txtNama = new JTextField(15);
    private JTextField txtLevel = new JTextField(15);

    private JButton btnSimpan = new JButton("Simpan ke DB");
    private JButton btnHapus = new JButton("Hapus Data");

    // JTable
    private DefaultTableModel tableModel;
    private JTable tableHero;

    public static void main(String[] args) {
        new AppViewGUI().buildUI();
    }

    public void buildUI() {

        JFrame frame = new JFrame("Database Guild Manager");
        frame.setSize(500, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // PANEL INPUT
        JPanel panelInput = new JPanel(new GridLayout(3, 2, 5, 5));

        panelInput.add(new JLabel("Nama Hero:"));
        panelInput.add(txtNama);

        panelInput.add(new JLabel("Level:"));
        panelInput.add(txtLevel);

        panelInput.add(btnSimpan);
        panelInput.add(btnHapus);

        // TABEL
        String[] kolom = {"ID", "Nama Hero", "Level"};

        tableModel = new DefaultTableModel(kolom, 0);
        tableHero = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(tableHero);

        // MASUKKAN KE FRAME
        frame.add(panelInput, BorderLayout.NORTH);
        frame.add(scrollPane, BorderLayout.CENTER);

        // EVENT & LOAD DATA
        initListeners();
        loadDataTabel();

        frame.setVisible(true);
    }

    // LOAD DATA KE TABEL
    private void loadDataTabel() {

        tableModel.setRowCount(0);

        List<Hero> daftarData = heroDAO.ambilSemuaHero();

        for (Hero h : daftarData) {

            Object[] barisTabel = {
                    h.getId(),
                    h.getNama(),
                    h.getLevel()
            };

            tableModel.addRow(barisTabel);
        }
    }

    // EVENT LISTENER
    private void initListeners() {

        // SIMPAN DATA
        btnSimpan.addActionListener(e -> {

            try {

                String nama = txtNama.getText();
                int level = Integer.parseInt(txtLevel.getText());

                Hero hBaru = new Hero(nama, level);

                heroDAO.simpanPahlawan(hBaru);

                JOptionPane.showMessageDialog(
                        null,
                        "Insert Database Sukses!"
                );

                txtNama.setText("");
                txtLevel.setText("");

                loadDataTabel();

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                        null,
                        "Level wajib berupa angka!"
                );
            }
        });

        // HAPUS DATA
        btnHapus.addActionListener(e -> {

            int selectedRow = tableHero.getSelectedRow();

            if (selectedRow == -1) {

                JOptionPane.showMessageDialog(
                        null,
                        "Pilih baris yang mau dihapus dulu!"
                );

                return;
            }

            int idTarget = (int) tableHero.getValueAt(selectedRow, 0);

            heroDAO.hapusHero(idTarget);

            loadDataTabel();

            JOptionPane.showMessageDialog(
                    null,
                    "Data berhasil dihapus dari Database!"
            );
        });
    }
}