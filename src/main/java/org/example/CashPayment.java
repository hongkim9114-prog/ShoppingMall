
package org.example;

public class CashPayment implements Payment {

    @Override
    public void pay(int amount) {
        System.out.println("현금 결제가 완료되었습니다.");
        System.out.println("결제 금액: " + amount + "원");
    }
}
