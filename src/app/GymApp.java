package app;
import model.Gym;
import model.Manager;
import model.Member;
import model.Tier;

public class GymApp {

    public static void main(String[] args) {
        Member liam = new Member(1, "Liam", Tier.BASIC);
        Member sophie = new Member(2,"Sophie");
        Gym gym = new Gym();
        Manager man = new Manager(1,"Joe", "Floor Manager");

        gym.addMember(liam);
        gym.addMember(sophie);

        gym.listAllMembers();
        System.out.println(Tier.BASIC.getDescription());

        System.out.println(man.getRole() + " " + man.getName());

        //System.out.println(liam);

    }
}
