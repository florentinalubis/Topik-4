public class Main {
    public static void main(String[] args) {

        // Membuat objek Goblin
        Goblin goblin = new Goblin("Goblin Kecil", 50);

        // Membuat objek Dragon
        Dragon dragon = new Dragon("Naga Api", 200, 75);

        // Memanggil method monsterSound()
        goblin.monsterSound();
        dragon.monsterSound();
    }
}