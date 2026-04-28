public class Dragon extends Monster {
    private int fireDamage;

    // Constructor Dragon
    public Dragon(String name, int baseHp, int fireDamage) {
        super(name, baseHp); // memanggil constructor Monster
        this.fireDamage = fireDamage;
    }

    // Override method
    @Override
    public void monsterSound() {
        System.out.println("ROOAAR! Naga menyemburkan api!");
    }
}