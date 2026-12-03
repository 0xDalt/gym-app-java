package model;

public record Payment(int memberId, double amount, PaymentMethod method) {
    public Payment{
        if(amount <=0){ throw new IllegalArgumentException("Amount must be above 1 inclusive");}
    }

    public double fee(){

        return switch(method){
            case CARD -> amount * 0.02;
            case PAYPAL -> amount * 0.017;
            case DIRECT_DEBIT -> amount * 0.025;
            case CASH , CRYPTO -> 0;
        };
    }
}
