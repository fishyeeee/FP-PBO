import java.util.List;

public abstract class GachaBanner {
    protected String id;
    protected String name;
    protected List<Item> pool;
    protected GachaAlgorithm algorithm;

    public GachaBanner(String id, String name, List<Item> pool, GachaAlgorithm algorithm) {
        this.id = id;
        this.name = name;
        this.pool = pool;
        this.algorithm = algorithm;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Item pull(PityTracker pityTracker) {
        return algorithm.roll(pool, pityTracker, id);
    }

    public abstract void showInfo();
}
