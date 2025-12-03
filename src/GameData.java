import java.util.ArrayList;
import java.util.List;

public class GameData {
    private static GameData instance;

    private List<Item> standardPool;
    private List<Item> eventPool;

    private GameData() {
        standardPool = new ArrayList<>();
        eventPool = new ArrayList<>();
        seedItems();
    }

    public static GameData getInstance() {
        if (instance == null) {
            instance = new GameData();
        }
        return instance;
    }

    private void seedItems() {
        // Standard pool
        Item rustySword = new WeaponItem("Rusty Sword", Rarity.COMMON, 5);
        Item ironSword = new WeaponItem("Iron Sword", Rarity.RARE, 15);
        Item dragonSlayer = new WeaponItem("Dragon Slayer", Rarity.EPIC, 40);
        Item excalibur = new WeaponItem("Excalibur", Rarity.LEGENDARY, 100);

        Item charLuna = new CharacterItem("Luna", Rarity.EPIC, "Ice");
        Item charAstra = new CharacterItem("Astra", Rarity.LEGENDARY, "Light");

        standardPool.add(rustySword);
        standardPool.add(ironSword);
        standardPool.add(dragonSlayer);
        standardPool.add(excalibur);
        standardPool.add(charLuna);
        standardPool.add(charAstra);

        // Event pool fokus ke karakter & senjata langka
        eventPool.add(ironSword);
        eventPool.add(dragonSlayer);
        eventPool.add(excalibur);
        eventPool.add(charLuna);
        eventPool.add(charAstra);
    }

    public List<Item> getStandardPool() {
        return standardPool;
    }

    public List<Item> getEventPool() {
        return eventPool;
    }
}
