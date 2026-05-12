public class Dungeon {
    static final String RED = "\u001B[31m";
    static final String BLUE = "\u001B[34m";
    static final String YELLOW = "\u001B[33m";
    static final String RESET = "\u001B[0m";

    private int size = 3;


    public void printLocation(Hero hero) {
        System.out.println(RESET + "\nMap of the dungeon:");

        for (int y = size - 1; y >= 0; y--) {
            for (int x = 0; x < size; x++) {
                System.out.print("(" + x + "," + y + ") ");
            }
            System.out.println();
        }
        System.out.println(RESET + "\nYou are currently in: " + BLUE + "(" + hero.getX()+ ", " + hero.getY() + ")." + RESET);
    }

    public boolean DragonLocation(Hero hero, Dragon dragon) {
        return hero.getX() == dragon.getX() && hero.getY() == dragon.getY();
    }
}