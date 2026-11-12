package model;

public class Member {


    private final int id;
    private String name;
    private Tier tier;


    public Member(int id, String name, Tier tier){
        this.id = id;
        this.name = name;
        this.tier = tier;
    }
    public Member(int id, String name){
        this(id, name, Tier.BASIC);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Tier getTier() {
        return tier;
    }

    public void setTier(Tier tier) {
        this.tier = tier;
    }
    @Override
    public String toString(){
        return name + " (" + tier + ") ";
    }
}

