package app;
import model.*;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class GymApp {

    public static void main(String[] args) {

        Member liam = new Member(1, "Liam", Tier.PREMIUM);
        Member sophie = new Member(2,"Sophie");
        Gym gym = new Gym();
        Manager man = new Manager(1,"Joe", "Floor Manager");


        List<String> days = new ArrayList<>();
        days.add("Monday");
        days.add("Friday");



        GymClass yoga = new GymClass( "yoga",days, LocalTime.of(18, 30));
        days.add("Sunday");
        System.out.println(days);
        System.out.println(yoga);



        gym.addMember(liam);
        gym.addMember(sophie);

        gym.listAllMembers();
        System.out.println(Tier.BASIC.getDescription());

        System.out.println(man.getRole() + " " + man.getName());

        //System.out.println(liam);

        List<Member> test = gym.findMembers(new PremiumFilter());
        System.out.println(test);

    }
}
