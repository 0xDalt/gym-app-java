package model;

public enum Tier{
    BASIC(30), STANDARD(45), PREMIUM(60);

    private final int price;


    public int getPrice() {
        return price;
    }

    Tier(int price) {
        this.price = price;
    }

    public String getDescription() {return name() + " - €" + getPrice() + " per month";
    }
}