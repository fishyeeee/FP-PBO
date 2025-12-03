public enum Rarity {
    COMMON(0.70),
    RARE(0.20),
    EPIC(0.09),
    LEGENDARY(0.01);

    private final double probability;

    Rarity(double probability) {
        this.probability = probability;
    }

    public double getProbability() {
        return probability;
    }

    public static Rarity rollRarity() {
        double r = Math.random();
        double cumulative = 0.0;
        for (Rarity rarity : values()) {
            cumulative += rarity.probability;
            if (r <= cumulative) {
                return rarity;
            }
        }
        return COMMON;
    }
}
