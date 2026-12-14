package grupp8djurhem;

public class Cat extends Animal {

    private String breed = "Okänd";

    public Cat() {

    }

    public Cat(String name, int age, String breed) {
        super(name, age);
        setBreed(breed);
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        if (breed != null && !breed.trim().isEmpty()) {
            this.breed = breed.trim();
        } else {
            System.out.println("Ogiltig ras. Behåller värdet: " + this.breed);
        }
    }

    @Override
    public String say() {
        return "Mjau!";
    }

    @Override
    public String run() {
        return "Cat sneaks quietly";
    }
    @Override
    public String toString() {
        return "Katt: " + getName() + ", Ålder: " + getAge() + ", Ras: " + getBreed();
    }
}