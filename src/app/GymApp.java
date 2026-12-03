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

        Payment p1 = new Payment(1, 60.00, PaymentMethod.CARD);
        Payment p2 = new Payment(2, 60.00, PaymentMethod.CRYPTO);

        System.out.println(p1 == p2);
        System.out.println(p1.equals(p2));
        System.out.println(p1.fee());

        List<Person> people = new ArrayList<>();
        people.add(liam);
        people.add(sophie);
        people.add(man);

        for(Person p : people){
            if( p instanceof Member){
                System.out.println(p.getName() +" is a member and" +
                        " there tier is "+((Member) p).getTier());
            } else if (p instanceof Manager){
                System.out.println(p.getName() + " job title "+ ((Manager) p).getJobTitle());
            }
        }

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
