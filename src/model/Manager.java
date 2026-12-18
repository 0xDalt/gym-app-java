package model;

public final class Manager extends Person {
private String jobTitle;

    public Manager(int id, String name, String jobTitle) {
        super(id, name);
        this.jobTitle = jobTitle;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    @Override
    public String toString(){
        return super.toString() + " - " + jobTitle;
    }

    @Override
   public String getRole(){
        return "Manager - " + jobTitle;
    }
}
