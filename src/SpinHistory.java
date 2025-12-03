import java.time.LocalDateTime;
import java.util.List;

public class SpinHistory {
    private LocalDateTime time;
    private String bannerName;
    private List<Item> items;

    public SpinHistory(LocalDateTime time, String bannerName, List<Item> items) {
        this.time = time;
        this.bannerName = bannerName;
        this.items = items;
    }

    public LocalDateTime getTime() {
        return time;
    }

    public String getBannerName() {
        return bannerName;
    }

    public List<Item> getItems() {
        return items;
    }
}
