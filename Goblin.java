public class Goblin extends Monster {

    // Constructor Goblin
    public Goblin(String name, int baseHp) {
        super(name, baseHp); // memanggil constructor Monster untuk set name & baseHp
    }

    // Override method
    @Override
    public void monsterSound() {
        System.out.println("Kikikik! Goblin mengendap-endap!");
    }
}