package grupp8djurhem;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] arg) {
        List<Animal> animals = new ArrayList<>();
        animals.add(new Dog("Janne", 4));
        animals.add(new Cat("Misse", 2, "Bondkatt"));
        animals.add(new Rabbit("Skutt", 1, "Vit"));
        animals.add(new Dog("Felix", 4));
        Menu.start(animals);
    }
    public static void addAnimal(List<Animal> animals, Animal animal) {
        if (animal != null) {
            animals.add(animal);
            System.out.println("Lade till: " + animal);
        }
    }

    public static void updateAnimal(List<Animal> animals, int index, String newName, int newAge, String extra) {
        if (index < 0 || index >= animals.size()) {
            System.out.println("Finns inget djur på plats " + index + " (giltigt intervall: 0-" + (animals.size() - 1) + ").");
            return;
        }

        Animal animal = animals.get(index);
        animal.setName(newName);
        animal.setAge(newAge);

        if (animal instanceof Cat cat && extra != null && !extra.isEmpty()) {
            cat.setBreed(extra);
        } else if (animal instanceof Rabbit rabbit && extra != null && !extra.isEmpty()) {
            rabbit.setColor(extra);
        }

        System.out.println("Uppdaterade: " + animal);
    }

    public static void removeAnimal(List<Animal> animals, int index) {
        if (index < 0 || index >= animals.size()) {
            System.out.println("Finns inget djur på plats " + index);
            return;
        }

        Animal removed = animals.remove(index);
        System.out.println("Tog bort: " + removed);
    }
}