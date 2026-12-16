package model;

public interface Priced {
    int getMonthlyPrice();

    private String euro (int amount){
        return "€" + amount;
    }

    default String priceSummary(){
        return euro(getMonthlyPrice())+ "a month, " + euro(getYearlyPrice()) + " a year ";
    }

    default int getYearlyPrice(){
        return getMonthlyPrice() * 12 ;
    }

    static int applyDiscount(int price, int percent){
        return price * (100 - percent) / 100;
    }
}
