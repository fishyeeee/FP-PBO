import java.util.List;

public interface GachaAlgorithm {
    Item roll(List<Item> pool, PityTracker pityTracker, String bannerId);
}
