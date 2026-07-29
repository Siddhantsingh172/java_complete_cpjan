public class laptop {
    String model;
    int price;
    laptop(String model, int price) {
        this.model = model;
        this.price = price;

    }

    @Override
    public String toString() {
        return "laptop{" +
                "model='" + model + '\'' +
                ", price=" + price +
                '}';
    }
}
