public class Enemy extends Character {
    String[] sentences = {"Véged!", "Meghalsz!", "Készülj a végzetedre!"};


    @Override
    public void useItem() {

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


    public Enemy(int health, int armor, int intelligence, int luck, int charisma, int stamina, String name, String race) {
        super(health, armor, intelligence, luck, charisma, stamina, name, race);
    }

    @Override
    public void attack(String weaponName, int damage, int range, int armorPenetration, int enemyHP, int enemyArmor, String enemyName) {

    }

    @Override
    public void defend(String enemyWeaponName, int damage, int range, int armorPenetration, int myHP, int myArmor, String myName) {

    }

}
