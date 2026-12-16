
package org.example;

public class Member {

    private String name;

    public Member(String name) {
        this.name = name;
    }

    public double getDiscountRate() {
        return 0.0;
    }

    public String getMemberType() {
        return "일반 회원";
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return getMemberType() + " - " + name
                + " (할인율: "
                + (int)(getDiscountRate() * 100) + "%)";
    }
}
