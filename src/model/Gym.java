package model;

import java.sql.Array;
import java.util.ArrayList;
import java.util.List;

/* Gym manages the collection of members
while Member class describes just one.
*/

public class Gym {
    // holds all gym members, private so only Gym can change the list
    private List<Member> members = new ArrayList<Member>();

    //adds one member object to the list
    public void addMember(Member member) {
        members.add(member);
    }

    public Member findMemberById(int id) {
        for (Member member : members) {
            if (member.getId() == id) {//compare member.GetId with id
                return member; //return the match
            }
        }
        return null;
    }

    public void removeMember(int id) {
        Member found = findMemberById(id); // call findMembers method to get ref to a Member object or null, found store ref to Member obj that has ID or null
        if (found != null) { //if not null
            members.remove(found);// remove the ref to the list
        }
    }

    public void listAllMembers() {
        for (Member member : members) {
            System.out.println(member);
        }
    }

    public List<Member> findMembers(MemberFilter filter){
        List<Member> matches = new ArrayList<>();
        for( Member member : members){
            if (filter.matches(member)){
                matches.add(member);
            }
        }
        return matches;
    }
    public void addMembers (Member ...newMembers){
        for (Member nm : newMembers){
            addMember(nm);
        }
    }
    // JEP 532: primitive types in patterns
    public int loyaltyDiscount(int months) {
        return switch (months) {
            case 0 -> 0;
            case int m when m < 6 -> 0;
            case int m when m < 12 -> 5;
            case int m -> 10;
        };
    }

    // String API: equalsIgnoreCase ignores capital letters
    public Member findMemberByName(String name) {
        for (Member member : members) {
            if (member.getName().equalsIgnoreCase(name)) {
                return member;
            }
        }
        return null;
    }

    // StringBuilder: one object, keep adding text to
    public String membersReport() {
        StringBuilder sb = new StringBuilder();
        sb.append("Gym report\n");
        for (Member member : members) {
            sb.append(member.getName());
            sb.append(" - ");
            sb.append(member.getTier());
            sb.append("\n");
        }
        return sb.toString();
    }

    public Member getMemberById(int id) throws MemberNotFoundException {
        Member found = findMemberById(id);
        if (found == null) {
            throw new MemberNotFoundException("No member with id " + id);
        }
        return found;
    }
}
