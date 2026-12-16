
package org.example;

public class VIPMember extends Member {

    public VIPMember(String name) {
        super(name);
    }

    @Override
    public double getDiscountRate() {
        return 0.10;
    }

    @Override
    public String getMemberType() {
        return "VIP 회원";
    }
}
