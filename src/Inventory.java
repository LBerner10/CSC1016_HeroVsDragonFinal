public class Inventory {

    private int healingPotions;
    private int gold;

    public Inventory() {
        this.healingPotions = 2; // hero starts with 2 heals
        this.gold = 0;
    }

    public int getGold() {
        return gold;
    }

    public void addGold(int amount) {
        gold += amount;
    }

    public int getHealingPotions() {
        return healingPotions;
    }

    public boolean usePotion(Hero hero) {
        if (healingPotions > 0) {
            hero.setHP(hero.getHP() + 50);
            healingPotions--;
            return true;
        }
        return false;
    }

    public void printInventory() {
        System.out.println("""
                =========================
                       INVENTORY
                =========================
                Healing Potions: """ + healingPotions + """
                 | Gold: """ + gold);
    }
}