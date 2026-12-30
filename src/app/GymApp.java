package app;

import model.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class GymApp {

    public static void main(String[] args) {

        // Scene 1: Members and tiers
        System.out.println("\n=== 1. Members and tiers ===");
        Member liam = new Member(1, "Liam", Tier.PREMIUM);
        Member sophie = new Member(2, "Sophie");
        System.out.println(liam);
        System.out.println(sophie);
        System.out.println(Tier.PREMIUM.getDescription());
        sophie.setTier(Tier.STANDARD);
        System.out.println("Sophie upgraded: " + sophie);


        // Scene 2: Person, Member, Manager
        System.out.println("\n=== 2. Person, Member, Manager ===");
        Manager joe = new Manager(3, "Joe", "Floor Manager");
        List<Person> people = new ArrayList<>();
        people.add(liam);
        people.add(sophie);
        people.add(joe);

        for (Person p : people) {
            System.out.println(p.getName() + " is a " + p.getRole());
        }

        for (Person p : people) {
            if (p instanceof Member m) {
                System.out.println(m.getName() + " pays for tier " + m.getTier());
            } else if (p instanceof Manager mgr) {
                System.out.println(mgr.getName() + " works as " + mgr.getJobTitle());
            }
        }


        // Scene 3: The gym's lists
        System.out.println("\n=== 3. The gym's lists ===");
        Gym gym = new Gym();
        gym.addMembers(liam, sophie);
        gym.listAllMembers();
        System.out.println("Search 'sophie': " + gym.findMemberByName("sophie"));
        System.out.println(gym.membersReport());

        // Scene 4: Finding and sorting members
        System.out.println("\n=== 4. Finding and sorting ===");
        System.out.println("Premium (class): " + gym.findMembers(new PremiumFilter()));
        System.out.println("Standard (lambda): " + gym.findMembers(m -> m.getTier() == Tier.STANDARD));

        var sorted = new ArrayList<Person>(people);
        sorted.sort(Comparator.comparing(Person::getName));
        sorted.forEach(System.out::println);

        // Scene 5: Priced interface
        System.out.println("\n=== 5. Priced interface ===");
        System.out.println("Monthly (abstract, written in Member): " + liam.getMonthlyPrice());
        System.out.println("Yearly (default method): " + liam.getYearlyPrice());
        System.out.println("Summary (default + private): " + liam.priceSummary());
        System.out.println("10% off 60 (static): " + Priced.applyDiscount(60, 10));

        // Scene 6: Immutable GymClass
        System.out.println("\n=== 6. Immutable GymClass ===");
        List<String> days = new ArrayList<>();
        days.add("Monday");
        days.add("Friday");
        GymClass yoga = new GymClass("yoga", days, LocalTime.of(18, 30));
        days.add("Sunday");
        yoga.getDays().add("Wednesday");
        System.out.println(yoga);

        String[] spinDays = {"Tuesday", "Thursday", "Saturday"};
        GymClass spin = new GymClass("spin", Arrays.asList(spinDays), LocalTime.of(7, 0));
        System.out.println(spin);


        // Scene 7: Payments
        System.out.println("\n=== 7. Payments ===");
        Payment p1 = new Payment(1, 60.00, PaymentMethod.CARD);
        Payment p2 = new Payment(1, 60.00, PaymentMethod.CARD);
        System.out.println(p1);
        System.out.println("p1 == p2: " + (p1 == p2));
        System.out.println("p1.equals(p2): " + p1.equals(p2));
        System.out.println("Card fee: " + p1.fee());

        // Scene 8: Exceptions
        System.out.println("\n=== 8. Exceptions ===");
        try {
            new Payment(3, 0, PaymentMethod.CASH);
        } catch (IllegalArgumentException e) {
            System.out.println("Payment refused: " + e.getMessage());
        }
        try {
            System.out.println("Looking up #1: " + gym.getMemberById(1));
            System.out.println("Looking up #99: " + gym.getMemberById(99));
        } catch (MemberNotFoundException e) {
            System.out.println("Lookup failed: " + e.getMessage());
        }

        // Scene 9: Java 26 - primitive patterns
        System.out.println("\n=== 9. Java 26: loyalty discount ===");
        liam.setJoined(LocalDate.of(2025, 9, 1));
        int months = liam.getMonthsAsMember();
        System.out.println("Liam joined " + liam.getJoined() + ", " + months + " months ago");
        System.out.println("Loyalty discount: " + gym.loyaltyDiscount(months) + "%");
        System.out.println("3 months: " + gym.loyaltyDiscount(3) + "%, 6 months: " + gym.loyaltyDiscount(6) + "%");
    }
}
