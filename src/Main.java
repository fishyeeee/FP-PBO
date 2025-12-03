import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // === Inisialisasi data & gacha machine ===
        System.out.println("[DEBUG] Inisialisasi GameData...");
        GameData data = GameData.getInstance();

        GachaAlgorithm defaultAlgo = new DefaultAlgorithm();

        List<GachaBanner> banners = new ArrayList<>();
        banners.add(new StandardBanner("STD", data.getStandardPool(), defaultAlgo));
        banners.add(new EventBanner("EVT", data.getEventPool(), defaultAlgo));

        GachaMachine machine = new GachaMachine(banners);

        // === Buat player ===
        System.out.print("Masukkan username player: ");
        String username = sc.nextLine();
        Player player = new Player(username);
        System.out.println("[DEBUG] Player dibuat: " + player.getUsername());

        sc.close();

        // === LAUNCH UI ===
        SwingUtilities.invokeLater(() -> {
            GachaUI ui = new GachaUI(player, machine);
            ui.setVisible(true);
        });
    }
}
