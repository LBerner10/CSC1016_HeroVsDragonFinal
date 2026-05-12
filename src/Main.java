import java.util.Scanner;

public class Main {

    static final String RED = "\u001B[31m";
    static final String BLUE = "\u001B[34m";
    static final String YELLOW = "\u001B[33m";
    static final String RESET = "\u001B[0m";

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) throws InterruptedException {

        System.out.println("""
                                                       .
                   ___------~~~~~~~~~~~----__         .:.         __----~~~~~~~~~~~------___
                 ~~ ~--__          ......====\\\\~~    .:::.    ~~//====......          __--~ ~~
                         ~\\ ...::::~~~~~~  //|||    .:::::.    |||\\\\  ~~~~~~::::... /~
                        -~~\\_            //  |||***.(:::::).***|||  \\\\            _/~~-
                             ~\\_        // *******.:|\\^^^/|:.******* \\\\        _/~
                                \\      / ********.::(>: :<)::.******** \\      /
                                 \\   /  ********.::::\\\\|//::::.********  \\   /
                                  \\ /   *******.:::::(o o):::::.*******   \\ /
                                   /.   ******.::::'*|V_V|***`::.******   .\\
                                     ~~--****.:::'***|___|*****`:.****--~~
                                           *.::'***//|___|\\\\*****`.*
                                           .:'  **/##|___|##\\**    .
                                          .    (v(VVV)___(VVV)v)
                \s
                   *********************************************************************************
                                           Welcome to Heroes Vs Dragons
                   *********************************************************************************
                """);

        System.out.println("""
                \s
                Choose what difficulty you would like to play:
                1. Easy
                2. Normal
                3. Hard
                Please enter you answer in the next line i.e. '1' or 'Normal' """);
        String input = scanner.nextLine();

        int hp = 175;
        int dmg = 15;

        if (input.equals("1") || input.equalsIgnoreCase("Easy")) {
            hp = 200;
            dmg = 20;
        } else if (input.equals("3") || input.equalsIgnoreCase("Hard")) {
            hp = 150;
            dmg = 10;
        }

        System.out.println(BLUE + "\nHP: " + hp + " | damage: " + dmg + RESET);

        Hero hero = new Hero(hp, dmg);

        Dragon[] dragons = new Dragon[3];
        dragons[0] = new Dragon(100, 20);
        dragons[1] = new Dragon(100, 20);
        dragons[2] = new Dragon(100, 20);

        Dungeon dungeon = new Dungeon();

        boolean result = BattleEngine.startBattle(hero, dragons, dungeon);

        if (result) {
            System.out.println(YELLOW + """
                   \s
                   *********************************************************************************
                                             VICTORY!
                   *********************************************************************************
                    """);
        } else {
            System.out.println(RED + """
                   \s
                   *********************************************************************************
                                               DEFEAT!
                   *********************************************************************************
                   """);
        }
    }
}