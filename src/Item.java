public abstract class Item {
    private String name;
    private Rarity rarity;

    public Item(String name, Rarity rarity) {
        this.name = name;
        this.rarity = rarity;
    }

    public String getName() {
        return name;
    }

    public Rarity getRarity() {
        return rarity;
    }

    public abstract void showInfo();

    @Override
    public String toString() {
        return "[" + rarity + "] " + name;
    }
}
