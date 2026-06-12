interface Fruit {
    boolean hasAPeel();
}

interface Vegetable {
    boolean hasARoot();
}

class Tomato implements Fruit, Vegetable {
    
    private String variety;
    private String color;

    public Tomato(String variety, String color) {
        this.variety = variety;
        this.color = color;
    }

    @Override
    public boolean hasAPeel() {
        return true; 
    }

    @Override
    public boolean hasARoot() {
        return false; 
    }

    public void printDetails() {
        System.out.println("=== Tomato Object Details ===");
        System.out.println("Variety          : " + this.variety);
        System.out.println("Color            : " + this.color);
        System.out.println("Has Peel (Fruit) : " + hasAPeel());
        System.out.println("Has Root (Veggie): " + hasARoot());
        System.out.println("=============================");
    }
}

public class Ass24 {
    public static void main(String[] args) {
        Tomato myTomato = new Tomato("Roma", "Crimson Red");
        myTomato.printDetails();
    }
}