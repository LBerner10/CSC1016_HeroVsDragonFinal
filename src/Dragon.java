import java.util.Random;

public class Dragon {
    private double HP;
    private int strength;
    private int x;
    private int y;

    private int healCount = 2;

    public Dragon(double HP, int strength) {
        this.HP = HP;
        this.strength = strength;

        Random rand = new Random();
        this.x = 1 + new Random().nextInt(2); // 1–2
        this.y = 1 + new Random().nextInt(2);
    }

    public double getHP() { return HP; }
    public void setHP(double HP) { this.HP = HP; }

    public int getStrength() { return strength; }

    public int getX() { return x;}
    public int getY() { return y;}

    public boolean tryHeal() {
        if(healCount > 0 && HP <= 40) {
            HP += 30;
            healCount--;
            System.out.println("The Dragon heals itself!");
            return true;
        }
        return false;
    }

    public int dropGold() {
        return 10 + new Random().nextInt(31);
    }
}