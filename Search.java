package grupp8djurhem;

import java.util.List;

public class Search {

    public static void searchByName(List<Animal> animals, String searchWord) {

        System.out.println("Search: " + searchWord);

        if (searchWord == null || searchWord.trim().isEmpty()) {
            System.out.println("Enter a search word.");
            return;
        }

        int count = 0;

        for (Animal animal : animals) {
            if (animal.getName().toLowerCase().contains(searchWord.toLowerCase())) {
                System.out.println(animal);
                count++;
            }
        }

        if (count == 0) {
            System.out.println("No animals found.");
        }
    }

    public static void searchByText(List<Animal> animals, String searchWord) {

        System.out.println("Search: " + searchWord);

        if (searchWord == null || searchWord.trim().isEmpty()) {
            System.out.println("Enter a search word.");
            return;
        }

        searchWord = searchWord.toLowerCase().trim();

        int count = 0;

        for (Animal animal : animals) {

            boolean match = animal.getName().toLowerCase().contains(searchWord)
                    || String.valueOf(animal.getAge()).contains(searchWord);

            // Search by breed
            if (animal instanceof Cat cat) {
                if (cat.getBreed() != null &&
                        cat.getBreed().toLowerCase().contains(searchWord)) {
                    match = true;
                }
            }

            // Search by color
            if (animal instanceof Rabbit rabbit) {
                if (rabbit.getColor() != null &&
                        rabbit.getColor().toLowerCase().contains(searchWord)) {
                    match = true;
                }
            }

            if (match) {
                System.out.println(animal);
                count++;
            }
        }

        if (count == 0) {
            System.out.println("No animals found.");
        }
    }
}