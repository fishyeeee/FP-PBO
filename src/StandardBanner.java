import java.util.List;

public class StandardBanner extends GachaBanner {
    public StandardBanner(String id, List<Item> pool, GachaAlgorithm algorithm) {
        super(id, "Standard Banner", pool, algorithm);
    }

    @Override
    public void showInfo() {
        System.out.println("Banner standar dengan semua item tersedia.");
        System.out.println("Drop rate: COMMON/RARE/EPIC/LEGENDARY sesuai default.");
    }
}
