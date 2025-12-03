public class WeaponItem extends Item {
    private int attackPower;

    public WeaponItem(String name, Rarity rarity, int attackPower) {
        super(name, rarity);
        this.attackPower = attackPower;
    }

    @Override
    public void showInfo() {
        System.out.println(getName() + " (ATK: " + attackPower + ")");
    }
}
