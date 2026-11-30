package model;
@FunctionalInterface

public interface MemberFilter {

    boolean matches (Member member) ;
}
