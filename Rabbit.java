package grupp8djurhem;

public class Rabbit extends Animal {

    private String color = "Okänd";

    public Rabbit() {

    }

    public Rabbit(String name, int age, String color) {
        super(name, age);
        setColor(color);
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        if (color != null && !color.trim().isEmpty()) {
            this.color = color.trim();
        } else {
            System.out.println("Ogiltig färg. Behåller värdet: " + this.color);
        }
    }

    @Override
    public String say() {
        return "Pip!";
    }

    @Override
    public String run() {
        return "Rabbit hops away";
    }

    @Override
    public String toString() {
        return "Kanin: " + getName() + ", Ålder: " + getAge() + ", Färg: " + getColor();
    }

}
