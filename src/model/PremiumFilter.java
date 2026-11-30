package model;

public class PremiumFilter implements MemberFilter{

    @Override
    public boolean matches(Member member) {
        if (member.getTier() == Tier.PREMIUM){
            return true;
        }
        return false;
    }
}
