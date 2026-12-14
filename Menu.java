package grupp8djurhem;

import java.util.List;
import java.util.Scanner;

public class Menu {
    private static final String STAFF_PASSWORD = "admin";

    public static void start(List<Animal> animals) {
        Scanner scanner = new Scanner(System.in);
        boolean isStaff = false;
        boolean running = true;

        while (running) {
            System.out.println("\n=== Djurhem Meny (" + (isStaff ? "Personal" : "Gäst") + ") ===");
            System.out.println("1. Visa alla djur");
            System.out.println("2. Sök djur efter namn");
            System.out.println("7. Fritextsökning");

            if (isStaff) {
                System.out.println("3. Lägg till djur");
                System.out.println("4. Ändra djur");
                System.out.println("5. Ta bort djur");
                System.out.println("6. Logga ut (byt till Gäst)");
            } else {
                System.out.println("3. Logga in som personal");
            }

            System.out.println("8. Visa statistik");
            System.out.println("0. Avsluta");
            System.out.print("Välj ett alternativ: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    showAnimals(animals);
                    break;
                case "2":
                    System.out.print("Ange namn att söka efter: ");
                    String searchWord = scanner.nextLine().trim();
                    Search.searchByName(animals, searchWord);
                    break;
                case "3":
                    if (isStaff) {
                        addAnimal(animals, scanner);
                    } else {
                        isStaff = loginAsStaff(scanner);
                    }
                    break;
                case "4":
                    if (isStaff) {
                        editAnimal(animals, scanner);
                    } else {
                        System.out.println("Ogiltigt val.");
                    }
                    break;
                case "5":
                    if (isStaff) {
                        removeAnimal(animals, scanner);
                    } else {
                        System.out.println("Ogiltigt val.");
                    }
                    break;
                case "6":
                    if (isStaff) {
                        isStaff = false;
                        System.out.println("Du är nu utloggad (Gäst).");
                    } else {
                        System.out.println("Ogiltigt val.");
                    }
                    break;
                case "7":
                    System.out.print("Ange sökord: ");
                    String freeText = scanner.nextLine().trim();
                    Search.searchByText(animals, freeText);
                    break;
                case "8":
                    AnimalStatistics.printStatistics(animals);
                    break;
                case "0":
                    running = false;
                    System.out.println("Programmet avslutas. Hej då!");
                    break;
                default:
                    System.out.println("Ogiltigt val, försök igen.");
                    break;
            }
        }
    }

    private static boolean loginAsStaff(Scanner scanner) {
        System.out.print("Ange lösenord för personal: ");
        String input = scanner.nextLine();
        if (STAFF_PASSWORD.equals(input)) {
            System.out.println("Inloggad som personal!");
            return true;
        }
        System.out.println("Fel lösenord. Du fortsätter som gäst.");
        return false;
    }

    private static void showAnimals(List<Animal> animals) {
        if (animals.isEmpty()) {
            System.out.println("Listan är tom.");
            return;
        }
        System.out.println("\n--- Alla djur ---");
        for (int i = 0; i < animals.size(); i++) {
            Animal animal = animals.get(i);
            System.out.println((i + 1) + ". " + animal + " | " + animal.run());
        }
    }

    private static void addAnimal(List<Animal> animals, Scanner scanner) {
        System.out.print("Vilken typ av djur? (1 = Hund, 2 = Katt, 3 = Kanin): ");
        String type = scanner.nextLine().trim();

        if (!type.equals("1") && !type.equals("2") && !type.equals("3")) {
            System.out.println("Okänd djurtyp, inget djur lades till.");
            return;
        }

        System.out.print("Namn: ");
        String name = scanner.nextLine().trim();

        int age = readInt(scanner, "Ålder (1-13): ");

        switch (type) {
            case "1":
                Main.addAnimal(animals, new Dog(name, age));
                break;
            case "2":
                System.out.print("Ras: ");
                String breed = scanner.nextLine().trim();
                Main.addAnimal(animals, new Cat(name, age, breed));
                break;
            case "3":
                System.out.print("Färg: ");
                String color = scanner.nextLine().trim();
                Main.addAnimal(animals, new Rabbit(name, age, color));
                break;
            default:
                break;
        }
    }

    private static void editAnimal(List<Animal> animals, Scanner scanner) {
        showAnimals(animals);
        if (animals.isEmpty()) {
            return;
        }

        int index = readInt(scanner, "Ange nummer på djuret du vill ändra: ") - 1;
        if (index < 0 || index >= animals.size()) {
            System.out.println("Ogiltigt nummer.");
            return;
        }

        Animal animal = animals.get(index);
        System.out.print("Nytt namn (lämna tomt för att behålla '" + animal.getName() + "'): ");
        String newName = scanner.nextLine().trim();
        if (newName.isEmpty()) {
            newName = animal.getName();
        }

        int newAge = animal.getAge();
        System.out.print("Ny ålder (lämna tomt för att behålla " + animal.getAge() + "): ");
        String ageInput = scanner.nextLine().trim();
        if (!ageInput.isEmpty()) {
            try {
                newAge = Integer.parseInt(ageInput);
            } catch (NumberFormatException e) {
                System.out.println("Ogiltig ålder, behåller nuvarande ålder.");
            }
        }

        String extra = "";
        if (animal instanceof Cat cat) {
            System.out.print("Ny ras (lämna tomt för att behålla '" + cat.getBreed() + "'): ");
            extra = scanner.nextLine().trim();
        } else if (animal instanceof Rabbit rabbit) {
            System.out.print("Ny färg (lämna tomt för att behålla '" + rabbit.getColor() + "'): ");
            extra = scanner.nextLine().trim();
        }

        Main.updateAnimal(animals, index, newName, newAge, extra);
    }

    private static void removeAnimal(List<Animal> animals, Scanner scanner) {
        showAnimals(animals);
        if (animals.isEmpty()) {
            return;
        }

        int index = readInt(scanner, "Ange nummer på djuret du vill ta bort: ") - 1;
        if (index < 0 || index >= animals.size()) {
            System.out.println("Ogiltigt nummer.");
            return;
        }

        Main.removeAnimal(animals, index);
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Skriv ett heltal, försök igen.");
            }
        }
    }
}
