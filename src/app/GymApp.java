package app;
import model.*;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Comparator;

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
            if( p instanceof Member per){
                System.out.println(per.getName() +" is a member and" +
                        " their tier is "+ per.getTier());
            } else if (p instanceof Manager m){
                System.out.println(m.getName() + " job title "+ (m.getJobTitle()));
            }
        }

        List<String> days = new ArrayList<>();
        days.add("Monday");
        days.add("Friday");



        GymClass yoga = new GymClass( "yoga",days, LocalTime.of(18, 30));
        days.add("Sunday");
        System.out.println(days);
        System.out.println(yoga);
        yoga.getDays().add("Wednesday");
        System.out.println(yoga);



        gym.addMembers(liam, sophie);

        gym.listAllMembers();
        System.out.println(liam.priceSummary());


        System.out.println(man.getRole() + " " + man.getName());

        //System.out.println(liam);

        List<Member> test = gym.findMembers(new PremiumFilter());
        System.out.println(test);

        List<Member> basics =  gym.findMembers(m -> m.getTier() == Tier.BASIC);
        System.out.println(basics);

        System.out.println(liam.getMonthlyPrice());

        System.out.println(Priced.applyDiscount(60,10));

        // primitive types in patterns
        System.out.println("3 months: " + gym.loyaltyDiscount(3) + "% off");
        System.out.println("6 months: " + gym.loyaltyDiscount(6) + "% off");
        System.out.println("24 months: " + gym.loyaltyDiscount(24) + "% off");


        liam.setJoined(LocalDate.of(2025, 9, 1));
        int months = liam.getMonthsAsMember();
        System.out.println("Liam joined " + liam.getJoined() +
                ", " + months + " months ago, so gets " + gym.loyaltyDiscount(months) + "% off");

        for (Person p : people) {
            System.out.println(p.getName() + " is a " + p.getRole());
        }

        var sorted = new ArrayList<Person>(people);
        sorted.sort(Comparator.comparing(Person::getName));

        sorted.forEach(System.out::println);

        // array: a fixed-size list of the days the gym runs spin classes
        String[] spinDays = {"Tuesday", "Thursday", "Saturday"};
        System.out.println("Spin runs " + spinDays.length + " days a week, first on " + spinDays[0]);
        GymClass spin = new GymClass("spin", Arrays.asList(spinDays), LocalTime.of(7, 0));
        System.out.println(spin);

        System.out.println(gym.findMemberByName("sophie"));
        System.out.println(gym.membersReport());
    }

}
