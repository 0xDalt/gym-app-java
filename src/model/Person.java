package model;

public abstract sealed class Person permits Member, Manager {
    private final int id;
    private String name;

    public Person(int id, String name){
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }
    public abstract String getRole();


    public String getName(){
        return name;
    }
    @Override
    public String toString(){
        return "#" + id + " " + name;
    }
}
