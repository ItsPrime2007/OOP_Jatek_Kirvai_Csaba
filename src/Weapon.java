public class Weapon extends Item{
    private int damage;
    private int range;
    private int armorPenetration;

    public int getDamage() {
        return damage;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

    public int getRange() {
        return range;
    }

    public void setRange(int range) {
        this.range = range;
    }

    public int getArmorPenetration() {
        return armorPenetration;
    }

    public void setArmorPenetration(int armorPenetration) {
        this.armorPenetration = armorPenetration;
    }

    public Weapon(String name, String description, int durability, int damage, int range, int armorPenetration) {
        super(name, description, durability);
        this.damage = damage;
        this.range = range;
        this.armorPenetration = armorPenetration;
    }
}
