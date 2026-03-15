import java.util.HashMap;

public abstract class Character {
    private int health; //max 120
    private int armor; //max 50
    private int intelligence; //max 30
    private int luck;
    private int charisma;
    private int stamina;
    private String name;
    private String race;
    private HashMap<Item, Integer> inventory = new HashMap<>();
    private int attackDamage;

    public int getAttackDamage() {
        return attackDamage;
    }

    public void setAttackDamage(int attackDamage) {
        this.attackDamage = attackDamage;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public int getArmor() {
        return armor;
    }

    public void setArmor(int armor) {
        this.armor = armor;
    }

    public int getIntelligence() {
        return intelligence;
    }

    public void setIntelligence(int intelligence) {
        this.intelligence = intelligence;
    }

    public int getLuck() {
        return luck;
    }

    public void setLuck(int luck) {
        this.luck = luck;
    }

    public int getCharisma() {
        return charisma;
    }

    public void setCharisma(int charisma) {
        this.charisma = charisma;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRace() {
        return race;
    }

    public void setRace(String race) {
        this.race = race;
    }

    public int getStamina() {
        return stamina;
    }

    public void setStamina(int stamina) {
        this.stamina = stamina;
    }

    public HashMap<Item, Integer> getInventory() {
        return inventory;
    }

    public void setInventory(Item item, Integer db) {
        inventory.put(item, db);
    }

    public Character(int health, int armor, int intelligence, int luck, int charisma, int stamina, String name, String race) {
        this.health = health;
        this.armor = armor;
        this.intelligence = intelligence;
        this.luck = luck;
        this.charisma = charisma;
        this.stamina = stamina;
        this.name = name;
        this.race = race;
    }

    public abstract void attack(String weaponName, int damage, int range, int armorPenetration, int enemyHP, int enemyArmor, String enemyName);

    public abstract void defend(String enemyWeaponName, int damage, int range, int armorPenetration, int myHP, int myArmor, String myName);
    public abstract void useItem();

    public abstract int tellHp();
    public abstract int tellArmor();
    public abstract String tellName();
    public abstract int tellIntelligence();
}
