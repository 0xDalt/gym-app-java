package model;

public class Member extends Person implements Priced{

    private Tier tier;

    public Member(int id, String name, Tier tier){
        super(id,name);
        this.tier = tier;
    }
    public Member(int id, String name){
        this(id, name, Tier.BASIC);
    }

    public Tier getTier() {
        return this.tier;
    }

    public void setTier(Tier tier) {
        this.tier = tier;
    }

    @Override
    public String toString(){
        return super.toString() + " (" + getTier() + ") ";
    }

    @Override
    public String getRole(){
        return "Member";
    }

    @Override
    public int getMonthlyPrice() {
    return getTier().getPrice();}
}

