public class Monster {
    protected String name;
    protected int baseHp;

    // Constructor untuk inisialisasi atribut
    public Monster(String name, int baseHp) {
        this.name = name;
        this.baseHp = baseHp;
    }

    // Method default
    public void monsterSound() {
        System.out.println("Grooaarrr! Monster mendekat!");
    }
}