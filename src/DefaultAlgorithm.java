import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class DefaultAlgorithm implements GachaAlgorithm {
    private Random random = new Random();

    @Override
    public Item roll(List<Item> pool, PityTracker pityTracker, String bannerId) {
        Rarity minRarity = pityTracker.getMinRarityForNextPull(bannerId);
        Rarity rarity = rollRarityWithMin(minRarity);

        List<Item> candidates = new ArrayList<>();
        for (Item item : pool) {
            if (item.getRarity() == rarity) {
                candidates.add(item);
            }
        }
        if (candidates.isEmpty()) {
            candidates = pool;
        }

        Item result = candidates.get(random.nextInt(candidates.size()));
        pityTracker.registerPull(bannerId, result.getRarity());
        return result;
    }

    private Rarity rollRarityWithMin(Rarity minRarity) {
        while (true) {
            Rarity rolled = Rarity.rollRarity();
            if (rolled.ordinal() >= minRarity.ordinal()) {
                return rolled;
            }
        }
    }
}
