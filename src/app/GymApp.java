package app;
import model.Member;
import model.Tier;

public class GymApp {

    public static void main(String[] args) {
        Member liam = new Member(1, "Liam", Tier.BASIC);
        Member sophie = new Member(2,"Sophie");

        System.out.println(sophie.getTier());
        System.out.println("user id"+ liam.getId()+" : "+ liam.getName());

        System.out.println("The basic price is " + Tier.BASIC.getPrice());
    }
}
