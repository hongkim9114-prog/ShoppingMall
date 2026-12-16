
package org.example;

public class GeneralMember extends Member {

    public GeneralMember(String name) {
        super(name);
    }

    @Override
    public double getDiscountRate() {
        return 0.03;
    }

    @Override
    public String getMemberType() {
        return "일반 회원";
    }
}
