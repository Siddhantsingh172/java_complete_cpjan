public class Bag {
    String color;
    String brand;
    int price;

    Bag(String color, String brand, int price) {
        super();
        this.color = color;
        this.brand = brand;
        this.price = price;
    }
    @Override
    public boolean equals(Object ob) {
        Bag bg = (Bag)ob;
        return  this.color==bg.color && this.brand=bg.brand && this.price==bg.price;
    }

    public static void main(String[] args) {
        Bag bag = new Bag("red", "Skybags", 1000);
        Bag bag2 = new Bag("blue", "American Tourister", 4000);
        System.out.println();

    }



}
