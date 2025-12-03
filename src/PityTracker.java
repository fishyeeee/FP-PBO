import java.util.HashMap;
import java.util.Map;

public class PityTracker {
    private Map<String, Integer> pityCounter = new HashMap<>();
    private static final int PITY_THRESHOLD = 20;

    public Rarity getMinRarityForNextPull(String bannerId) {
        int count = pityCounter.getOrDefault(bannerId, 0);
        if (count >= PITY_THRESHOLD) {
            return Rarity.EPIC;
        }
        return Rarity.COMMON;
    }

    public void registerPull(String bannerId, Rarity gotRarity) {
        if (gotRarity.ordinal() >= Rarity.EPIC.ordinal()) {
            pityCounter.put(bannerId, 0);
        } else {
            int curr = pityCounter.getOrDefault(bannerId, 0);
            pityCounter.put(bannerId, curr + 1);
        }
    }
}
