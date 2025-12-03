import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GachaUI extends JFrame {

    private Player player;
    private GachaMachine machine;

    private JLabel saldoLabel;

    public GachaUI(Player player, GachaMachine machine) {
        this.player = player;
        this.machine = machine;

        setTitle("Gacha Machine 2.0");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout());

        // === Panel Atas (Info Player)
        JPanel top = new JPanel();
        saldoLabel = new JLabel("Saldo: " + player.getBalance());
        top.add(saldoLabel);

        // === Panel Tengah (Tombol)
        JPanel center = new JPanel();
        center.setLayout(new GridLayout(3, 1, 10, 10));

        JButton btnTopUp = new JButton("Top Up");
        JButton btnSingle = new JButton("Single Pull");
        JButton btnMulti = new JButton("10x Pull");

        center.add(btnTopUp);
        center.add(btnSingle);
        center.add(btnMulti);

        // === Panel Bawah
        JPanel bottom = new JPanel();
        JButton btnInventory = new JButton("Inventory");
        JButton btnHistory = new JButton("History");
        bottom.add(btnInventory);
        bottom.add(btnHistory);

        add(top, BorderLayout.NORTH);
        add(center, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        // === EVENT LISTENER ===

        btnTopUp.addActionListener(e -> {
            String input = JOptionPane.showInputDialog(this, "Top up berapa?");
            if (input != null) {
                try {
                    int jumlah = Integer.parseInt(input);
                    player.topUp(jumlah);
                    updateSaldo();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Input tidak valid");
                }
            }
        });

        btnSingle.addActionListener(e -> {
            GachaBanner banner = pilihBanner();
            if (banner != null) {
                machine.singlePull(player, banner);
                updateSaldo();
                JOptionPane.showMessageDialog(this, "Hasil single pull:\n" +
                        player.getInventory().get(player.getInventory().size() - 1));
            }
        });

        btnMulti.addActionListener(e -> {
            GachaBanner banner = pilihBanner();
            if (banner != null) {
                machine.multiPull(player, banner);
                updateSaldo();
                JOptionPane.showMessageDialog(this, "10x pull selesai!\n" +
                        "Cek Inventory untuk lihat hasilnya.");
            }
        });

        btnInventory.addActionListener(e -> tampilkanInventory());
        btnHistory.addActionListener(e -> tampilkanHistory());
    }

    private GachaBanner pilihBanner() {
        String[] options = {"Standard Banner", "Event Banner"};
        int choice = JOptionPane.showOptionDialog(
                this,
                "Pilih Banner:",
                "Banner",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[0]
        );

        if (choice == 0) return machine.getBannerByIndex(1);
        if (choice == 1) return machine.getBannerByIndex(2);
        return null;
    }

    private void tampilkanInventory() {
        StringBuilder sb = new StringBuilder();
        for (Item item : player.getInventory()) {
            sb.append(item).append("\n");
        }
        JOptionPane.showMessageDialog(this, sb.length() == 0 ? "Inventory kosong" : sb.toString());
    }

    private void tampilkanHistory() {
        StringBuilder sb = new StringBuilder();
        for (SpinHistory h : player.getHistories()) {
            sb.append(h.getTime()).append(" | ").append(h.getBannerName()).append("\n");
            for (Item item : h.getItems()) {
                sb.append("  - ").append(item).append("\n");
            }
            sb.append("\n");
        }
        JOptionPane.showMessageDialog(this, sb.length() == 0 ? "Belum ada history" : sb.toString());
    }

    private void updateSaldo() {
        saldoLabel.setText("Saldo: " + player.getBalance());
    }
}
