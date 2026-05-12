import java.util.Scanner;
import java.util.Random;

public class BattleEngine {

    private static double heroMaxHP = 200;
    private static double dragonMaxHP = 100;

    private static Scanner scanner = new Scanner(System.in);
    private static Random random = new Random();

    static final String RED = "\u001B[31m";
    static final String BLUE = "\u001B[34m";
    static final String YELLOW = "\u001B[33m";
    static final String RESET = "\u001B[0m";


    private static boolean UltAttack = true;
    private static boolean SpAttack = true;
    private static int specialCooldown = 0;

    public static boolean startBattle(Hero hero, Dragon[] dragons, Dungeon dungeon) throws InterruptedException {

        while (true) {

            System.out.print("\033[H\033[2J");
            System.out.flush();

            // Check win/lose
            boolean allDead = true;
            for (Dragon d : dragons) {
                if (d.getHP() > 0) allDead = false;
            }

            if (hero.getHP() <= 0) return false;
            if (allDead) return true;

            dungeon.printLocation(hero);
            hero.getInventory().printInventory();

            // MOVE HERO
            System.out.println("\nMove: W(up), S(down), A(left), D(right)");
            String move = scanner.nextLine();

            if (move.equalsIgnoreCase("H")) {
                if (hero.getInventory().usePotion(hero)) {
                    System.out.println(BLUE + "You used a healing potion!" + RESET);
                } else {
                    System.out.println(RED + "No potions left!" + RESET);
                }
                continue;
            }

            if (move.equalsIgnoreCase("I")) {
                hero.getInventory().printInventory();
                continue;
            }

            int newX = hero.getX();
            int newY = hero.getY();

            switch (move.toUpperCase()) {
                case "W" -> newY++;
                case "S" -> newY--;
                case "A" -> newX--;
                case "D" -> newX++;
                default -> System.out.println(RED + "Invalid move");
            }

            if (newX >= 0 && newX < 3 && newY >= 0 && newY < 3) {
                hero.move(newX - hero.getX(), newY - hero.getY());
            } else {
                System.out.println(RED + "You cannot go that way, that is a wall!" + RESET);
            }

            // Check if hero meets a dragon
            boolean foughtThisTurn = false;
            for (Dragon d : dragons) {

                if (d.getHP() > 0 && dungeon.DragonLocation(hero, d)) {

                    System.out.println(RED + "\nA WILD DRAGON APPEARS!" + RESET);

                    while (d.getHP() > 0 && hero.getHP() > 0) {

                        // ===================== UI (POKEMON STYLE) =====================
                        System.out.println("\n+--------------------------------------+");
                        System.out.println("|             DRAGON                   |");
                        System.out.println("| HP: " + d.getHP());
                        System.out.println("| [" + createHPBar(d.getHP(), 100.0) + "]");
                        System.out.println("+--------------------------------------+");

                        System.out.println("\n            VS\n");

                        System.out.println("+--------------------------------------+");
                        System.out.println("|               HERO                   |");
                        System.out.println("| HP: " + hero.getHP());
                        System.out.println("| [" + createHPBar(hero.getHP(), heroMaxHP) + "]");
                        System.out.println("| Gold: " + hero.getInventory().getGold());
                        System.out.println("+--------------------------------------+");

                        // ===================== ACTION MENU =====================
                        System.out.println("""
                        +--------------------------------------+
                        |            WHAT WILL YOU DO?         |
                        +--------------------------------------+
                        | 1. Attack                           |
                        | 2. Inventory                        |
                        | 3. Heal                            |
                        +--------------------------------------+
                        """);

                        String input = scanner.nextLine();

                        // INVENTORY
                        if (input.equals("2")) {
                            hero.getInventory().printInventory();
                            continue;
                        }

                        // HEAL
                        if (input.equals("3")) {
                            if (hero.getInventory().usePotion(hero)) {
                                System.out.println(BLUE + "You healed yourself!" + RESET);
                            } else {
                                System.out.println(RED + "No potions left!" + RESET);
                            }
                        }

                        // ATTACK
                        if (input.equals("1")) {
                            heroAttack(hero, d, dragons);
                        }

                        // ===================== DRAGON TURN =====================
                        if (d.getHP() > 0) {

                            d.tryHeal(); // dragon healing system

                            System.out.println(RED + "\nDragon attacks!" + RESET);
                            Thread.sleep(1000);

                            dragonAttackSingle(hero, d);
                        }

                        // ===================== LOOT =====================
                        if (d.getHP() <= 0) {
                            d.setHP(0);
                            int gold = d.dropGold();
                            hero.getInventory().addGold(gold);
                            System.out.println(YELLOW + "\nDragon defeated! You gained " + gold + " gold!" + RESET);
                            Thread.sleep(1500);
                            break;
                        }
                    }
                }
            }
        }
    }

    private static void dragonAttackSingle(Hero hero, Dragon d) throws InterruptedException {

        Thread.sleep(400);

        int attack = random.nextInt(2);
        int attacktype = random.nextInt(6);

        if (attack != 0) {
            if(attacktype <= 1) {
                System.out.println(RED + "The Dragon hits you with a his claw!");
                hero.setHP(hero.getHP() - d.getStrength());
            } else if (attacktype <= 4 && attacktype > 1) {
                System.out.println(RED + "The Dragon hits you with a his tail!");
                hero.setHP(hero.getHP() - d.getStrength() * 1.1);
            } else {
                System.out.println(RED + "The Dragon missed his attack");
            }
        } else {
            if (attacktype <= 4) {
                hero.setHP(hero.getHP() - d.getStrength() * 1.5);
                System.out.println(RED + "The Dragon uses fireball!");
            } else if (attacktype == 5) {
                System.out.println(RED + "The Dragon bites you and throws you back to the main room");
                hero.setHP(hero.getHP() - d.getStrength() * 0.5);
                hero.setX(1);
                hero.setY(1);
            }
        }

        System.out.println(BLUE + "\nHero's HP: " + hero.getHP() + RESET);
        System.out.println(BLUE + "Dragon's HP: " + d.getHP() + RESET);

    }

    private static void heroAttack(Hero hero, Dragon dragon, Dragon[] dragons) {

        if(specialCooldown > 0) {
            specialCooldown--;
        }

        System.out.println(RESET + """
                Choose what attack you will do the dragon:
                1. Ultimate- once per game
                2. Melee- any time
                3. Special- once every 3 turns
                Enter your answer on the next line i.e. '1' or 'melee':""");
        String input = scanner.nextLine();
        System.out.println();

        if (input.equals("1") && UltAttack) {
            dragon.setHP(0);
            UltAttack = false;
            System.out.println(BLUE + "Congratulations, you used your ultimate attack!");
        }
        else if (input.equals("3") && SpAttack) {
            if (specialCooldown == 0) {
                dragon.setHP(dragon.getHP() - hero.getStrength() * 3);
                specialCooldown = 3;
                System.out.println(BLUE + "You used a SPECIAL attack!");
            } else {
                System.out.println(RED + "Special is on cooldown for " + specialCooldown + " more turns!");
                return;
            }
            System.out.println(BLUE + "You hit the dragon with a special attack.");
        }
        else if (input.equals("2")) {
            dragon.setHP(dragon.getHP() - hero.getStrength());
            System.out.println(BLUE + "You hit the dragon with a melee attack");
        }
        else {
            System.out.println(RED + "That attack is unavailable.");
            return;
        }
        System.out.println();
        printDragonStatus(dragons);

        if (dragon.getHP() <= 0) {
            dragon.setHP(0);
            System.out.println(YELLOW + "Congratulations, you killed the dragon");
        }
    }

    //Status display//
    public static void printDragonStatus(Dragon[] dragons) {
        System.out.print(BLUE + "Dragon HPs: ");
        for (int i = 0; i < dragons.length; i++) {
            System.out.print("Dragon " + (i + 1) + "'s HP: " + dragons[i].getHP() + " | ");
        }
        System.out.println(RESET);
    }

    public static String createHPBar(double current, double max) {
        int totalBars = 20;

        if (current < 0) current = 0;

        int filled = (int) ((current / max) * totalBars);

        StringBuilder bar = new StringBuilder();

        for (int i = 0; i < totalBars; i++) {
            if (i < filled) bar.append("█");
            else bar.append("░");
        }

        return bar.toString();
    }
}
