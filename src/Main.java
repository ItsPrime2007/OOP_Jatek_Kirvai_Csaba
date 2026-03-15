import java.io.RandomAccessFile;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random r= new Random();

        String[] races = {"ork", "ember", "tünde", "törp"};

        ArrayList<Item> items = new ArrayList<>();
        Weapon fakard = new Weapon("Fakard", "Gyakori tárgy. Gyenge. Hamar eltörik.", 10, 25, 4, 20);
        items.add(fakard);
        Weapon ij = new Weapon("Íj", "Gyakori tárgy. Közepes páncélátütés. Használatához nyíl szükséges.", 10, 40, 8, 35);
        items.add(ij);
        Item nyil = new Item("Nyíl", "Gyakori tárgy. Íj használatához szükséges.", 1);
        items.add(nyil);

        System.out.println("Add meg a neved: ");
        String bemenet = input.nextLine();

        Player p1 = new Player(100, r.nextInt(50) + 1, 15, 12, 30, 20, bemenet, races[r.nextInt(4)]);

        p1.getInventory().put(fakard, 1);
        p1.getInventory().put(ij, 1);
        p1.getInventory().put(nyil, 10);

        ArrayList<Enemy> enemies = new ArrayList<>();

        for (int i = 0; i < 10; i++) {
            String raceLocal = races[r.nextInt(4)];
            int hpLocal = r.nextInt(50) + 50;
            int armorLocal = r.nextInt(50) + 1;
            int inteligenceLocal = r.nextInt(31);

            String[] enemyNames = {
                    "Aelrion",
                    "Thalindra",
                    "Vaelorin",
                    "Mystrava",
                    "Kaelthar",
                    "Sylvarion",
                    "Dravaryn",
                    "Elyndor",
                    "Zythera",
                    "Valmyrion"
            };

            String nameLocal = enemyNames[r.nextInt(10)];
            enemies.add(new Enemy(hpLocal, armorLocal, inteligenceLocal, 12, 30, 20, nameLocal, raceLocal));
        }

        for (Enemy enemy : enemies) {
            enemy.setInventory(fakard, 1);
            enemy.setInventory(ij, 1);
            enemy.setInventory(nyil, r.nextInt(10));
        }

        System.out.println("Kezdés/Betöltés/Kilépés");
        bemenet = input.nextLine();

        int enemiesDb = enemies.size() - 1;

        if (bemenet.equals("Kezdés")) {
            while (!bemenet.equals("Kilépés") && p1.getHealth() > 0 && !enemies.isEmpty()) {

                System.out.println("Valami lore.....\n");

                Enemy enemyLocal = enemies.get(r.nextInt(enemies.size()));

                System.out.println("Felbukkant egy ellenséges " + enemyLocal.getRace() + ", " + enemyLocal.getName() + "!");

                System.out.println("\nTámadás/Leltár/Tárgy használata/Kilépés");
                bemenet = input.nextLine();

                while (p1.getHealth() > 0 && enemyLocal.getHealth() > 0) {
                    if (bemenet.equals("Támadás")) {
                        System.out.println("\nMivel akarsz támadni?");
                        bemenet = input.nextLine();
                        Weapon usedItem = null;
                        for (Item item : items) {
                            if (item.getName().equals(bemenet)) {
                                usedItem = (Weapon) item;
                            }
                        }
                        if (usedItem == ij) {
                            if (p1.getInventory().get(nyil) == 0) {
                                System.out.println("\nFenébe, nincs több nyilam!");
                            } else {
                                p1.attack(bemenet.toLowerCase(), usedItem.getDamage(), usedItem.getRange(), usedItem.getArmorPenetration(), enemyLocal.getHealth(), enemyLocal.getArmor(), enemyLocal.getName());
                                p1.getInventory().put(nyil, p1.getInventory().get(nyil) - 1);
                            }
                        }
                        else {
                            p1.attack(bemenet.toLowerCase(), usedItem.getDamage(), usedItem.getRange(), usedItem.getArmorPenetration(), enemyLocal.getHealth(), enemyLocal.getArmor(), enemyLocal.getName());
                        }
                        int damageDealt = p1.getAttackDamage();
                        enemyLocal.setHealth(enemyLocal.getHealth() - damageDealt);
                        System.out.println(damageDealt + " sebzést vittél be ezzel: " + usedItem.getName());
                        System.out.println("Ellenség életereje: " + enemyLocal.getHealth() + "HP");

                        //Enemy turn

                        int chance = r.nextInt(2);

                        Weapon enemyWeapon;

                        if (chance == 0) {
                            enemyWeapon = fakard;
                        } else {
                            enemyWeapon = ij;
                        }

                        if (enemyWeapon == ij) {
                            if (enemyLocal.getInventory().get(nyil) == 0) {
                                System.out.println("Fenébe, nincs több nyilam!");
                            } else {
                                p1.defend(enemyWeapon.getName(), enemyWeapon.getDamage(), enemyWeapon.getRange(), enemyWeapon.getArmorPenetration(), p1.getHealth(), p1.getArmor(), p1.getName());
                                enemyLocal.getInventory().put(nyil, enemyLocal.getInventory().get(nyil) - 1);
                            }
                        } else {
                            p1.defend(enemyWeapon.getName(), enemyWeapon.getDamage(), enemyWeapon.getRange(), enemyWeapon.getArmorPenetration(), p1.getHealth(), p1.getArmor(), p1.getName());
                        }

                        if (enemyLocal.getHealth() <= 0) {
                            System.out.println("\n" + enemyLocal.getName() + " meghalt!");
                            enemies.remove(enemyLocal);
                            if (!enemies.isEmpty()) {
                                System.out.println("Tovább bandukolsz a kazamatában.");
                            }
                        }

                        System.out.println("\nTámadás/Leltár/Tárgy használata/Kilépés");
                        bemenet = input.nextLine();

                    }else if (bemenet.equals("Leltár")){
                        for (Map.Entry<Item, Integer> dolog : p1.getInventory().entrySet()) {
                            System.out.println(dolog.getKey().getName() + " " + dolog.getValue() + " db");
                        }
                        System.out.println("\n");
                    } else if (bemenet.equals("Tárgy használata(Fejlesztés alatt)")) {
                        System.out.println("Ezt még nem használhatod");
                    } else {
                        System.out.println("Játék vége!");
                        break;
                    }
                }
            }
            System.out.println("Játék vége!");

            if (enemies.isEmpty()) {
                System.out.println("Küldetésed sikerrel járt!");
            } else {
                System.out.println("Küldetésed kudarcba fulladt!");
            }
        } else if (bemenet.equals("Betöltés")) {

        } else if (bemenet.equals("Kilépés")) {
            System.out.println("Valami lore.....\n");
            System.out.println("Bár küldetésed még el sem kezdődött, te gyáván máris feladtad...");
        }


    }
}