import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class GachaMachine {
    private static final int SINGLE_COST = 100;
    private static final int MULTI_COST = 900;

    private List<GachaBanner> banners;
    private PityTracker pityTracker = new PityTracker();

    public GachaMachine(List<GachaBanner> banners) {
        this.banners = banners;
    }

    public void listBanners() {
        int i = 1;
        for (GachaBanner banner : banners) {
            System.out.println(i++ + ". " + banner.getName() + " (ID: " + banner.getId() + ")");
        }
    }

    public GachaBanner getBannerByIndex(int index) {
        if (index < 1 || index > banners.size()) return null;
        return banners.get(index - 1);
    }

    public void singlePull(Player player, GachaBanner banner) {
        if (!player.deductBalance(SINGLE_COST)) {
            System.out.println("Saldo tidak cukup! Butuh " + SINGLE_COST + " koin.");
            return;
        }
        Item item = banner.pull(pityTracker);
        player.addItem(item);

        List<Item> result = new ArrayList<>();
        result.add(item);
        SpinHistory history = new SpinHistory(LocalDateTime.now(), banner.getName(), result);
        player.addHistory(history);

        System.out.println("Hasil single pull:");
        System.out.println("→ " + item);
    }

    public void multiPull(Player player, GachaBanner banner) {
        if (!player.deductBalance(MULTI_COST)) {
            System.out.println("Saldo tidak cukup! Butuh " + MULTI_COST + " koin.");
            return;
        }

        List<Item> result = new ArrayList<>();
        System.out.println("Hasil 10x pull:");
        for (int i = 0; i < 10; i++) {
            Item item = banner.pull(pityTracker);
            player.addItem(item);
            result.add(item);
            System.out.println((i + 1) + ". " + item);
        }

        SpinHistory history = new SpinHistory(LocalDateTime.now(), banner.getName(), result);
        player.addHistory(history);
    }
}
