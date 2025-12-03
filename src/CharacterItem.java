public class CharacterItem extends Item {
    private String element;

    public CharacterItem(String name, Rarity rarity, String element) {
        super(name, rarity);
        this.element = element;
    }

    @Override
    public void showInfo() {
        System.out.println(getName() + " - Element: " + element);
    }
}
