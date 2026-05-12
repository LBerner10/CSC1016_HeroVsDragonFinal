public class Hero {
    private double HP;
    private int Strength;
    private int x;
    private int y;
    private Inventory inventory;
    private double maxHP;

    public Hero(double HP, int Strength) {
        this.HP = HP;
        this.maxHP = HP;
        this.Strength = Strength;
        this.x = 1;
        this.y = 1;
        this.inventory = new Inventory();
    }

    public double getHP() { return HP;}
    public void setHP(double HP) {this.HP = HP;}

    public int getStrength() { return Strength;}

    public int getX() { return x;}
    public void setX(int x) {this.x = x;}

    public int getY() { return y;}
    public void setY(int y) {this.y = y;}

    public Inventory getInventory() {
        return inventory;
    }

    public void move(int dx, int dy) {
        x += dx;
        y += dy;
    }
    public static void setHeroMaxHP(double hp) {
        double heroMaxHP = hp;
    }
}
