import java.util.Random;

public class Player extends Character{
    public Player(int health, int armor, int intelligence, int luck, int charisma, int stamina, String name, String race) {
        super(health, armor, intelligence, luck, charisma, stamina, name, race);
    }

    Random r= new Random();

    @Override
    public void attack(String weaponName, int damage, int range, int armorPenetration, int enemyHP, int enemyArmor, String enemyName) {
        System.out.println("\n" + sentences[r.nextInt(3)]);
        System.out.println("Ezt használtad: " + weaponName);
        int attackDamageLocal = 0;
        if (armorPenetration >= enemyArmor) {
            attackDamageLocal = r.nextInt(damage - 4) + 5;
        } else {
            attackDamageLocal = (r.nextInt(damage - 4) + 5) / 2;
        }
        if (r.nextInt(100) < 5) {
            attackDamageLocal *= 2;
            System.out.println("KRITIKUS TALÁLAT!");
        }
        setAttackDamage(attackDamageLocal);
    }

    @Override
    public void defend(String enemyWeaponName, int damage, int range, int armorPenetration, int myHP, int myArmor, String myName) {
        System.out.println("\n" + sentences[r.nextInt(3)]);
        System.out.println("\nEllenség ezt használta: " + enemyWeaponName);
        int attackDamageDefend = 0;
        if (armorPenetration >= myArmor) {
            attackDamageDefend = r.nextInt(damage - 4) + 5;
            setHealth(getHealth() - attackDamageDefend);
        } else {
            attackDamageDefend = (r.nextInt(damage - 4) + 5) / 2;
            setHealth(getHealth() - attackDamageDefend);
        }
        System.out.println("Sebzést kaptál: " + attackDamageDefend);
        System.out.println("Életed maradt: " + getHealth() + "HP");
    }

    @Override
    public void useItem() {
        if (getInventory().isEmpty()) {
            System.out.println("Nincs egy használható tárgyad sem!");
        } else {

        }
    }

    @Override
    public int tellHp() {
        return getHealth();
    }

    @Override
    public int tellArmor() {
        return getArmor();
    }

    @Override
    public String tellName() {
        return getName();
    }

    @Override
    public int tellIntelligence() {
        return getIntelligence();
    }

    public static void reason() {

    };

    String[] sentences = {"Véged!", "Meghalsz!", "Készülj a végzetedre!"};

    String[] reasons = {"Oldjuk meg békésen!", "Biztos vagy ebben?", "Még megadhatod magad!"};
}
