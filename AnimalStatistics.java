package grupp8djurhem;

import java.util.List;

public class AnimalStatistics {

    public static void printStatistics(List<Animal> animals) {
        if (animals == null || animals.isEmpty()) {
            System.out.println("Inga djur i listan för att visa statistik.");
            return;
        }

        int dogs = 0;
        int cats = 0;
        int rabbits = 0;
        int totalAge = 0;
        Animal oldest = animals.get(0);

        for (Animal animal : animals) {
            if (animal instanceof Dog) {
                dogs++;
            } else if (animal instanceof Cat) {
                cats++;
            } else if (animal instanceof Rabbit) {
                rabbits++;
            }

            totalAge += animal.getAge();

            if (animal.getAge() > oldest.getAge()) {
                oldest = animal;
            }
        }

        double averageAge = (double) totalAge / animals.size();

        System.out.println("\n=== Djurhemsstatistik ===");
        System.out.println("Totalt antal djur: " + animals.size());
        System.out.println("Hundar: " + dogs);
        System.out.println("Katter: " + cats);
        System.out.println("Kaniner: " + rabbits);
        System.out.printf("Medelålder: %.1f år%n", averageAge);
        System.out.println("Äldsta djuret: " + oldest.getName() + " (" + oldest.getAge() + " år)");
    }
}
