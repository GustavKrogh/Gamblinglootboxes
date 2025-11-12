package models;

public class LootCrate {
    private String id;
    private int price;

    public LootCrate(String id, int price) {
        this.id = id;
        this.price = price;
    }

    public String getId() {
        return id;
    }

    public int getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "LootCrate{" +
                "id='" + id + '\'' +
                ", price=" + price +
                '}';
    }
}

