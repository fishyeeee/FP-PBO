import java.util.List;

public class EventBanner extends GachaBanner {
    public EventBanner(String id, List<Item> pool, GachaAlgorithm algorithm) {
        super(id, "Event Banner", pool, algorithm);
    }

    @Override
    public void showInfo() {
        System.out.println("Banner event dengan rate-up karakter tertentu.");
        System.out.println("Pool item lebih fokus ke karakter dan senjata langka.");
    }
}
