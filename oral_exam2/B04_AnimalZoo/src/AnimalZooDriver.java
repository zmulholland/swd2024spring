public class AnimalZooDriver {
    public static void main(String[] args) {
        Lion lion = new Lion("Bob", 4, 20, 1969);
        Animal animal = lion;
        System.out.println(animal.feed());
        System.out.println(animal);
    }
}
