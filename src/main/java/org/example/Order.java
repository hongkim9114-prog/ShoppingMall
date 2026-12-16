
package org.example;

import java.util.ArrayList;
import java.util.List;

public class Order {

    private Member member;
    private List<OrderItem> items = new ArrayList<>();

    public Order(Member member) {
        this.member = member;
    }

    // 주문 상품 추가
    public void addItem(Product product, int quantity) {
        items.add(new OrderItem(product, quantity));
    }

    // 할인 전 총액 계산
    public int getTotalPrice() {

        int total = 0;

        for (OrderItem item : items) {
            total += item.getPrice();
        }

        return total;
    }

    // 할인 적용 후 금액 계산
    public int getFinalPrice() {

        double discount = member.getDiscountRate();

        return (int)(getTotalPrice() * (1 - discount));
    }

    // 주문 내역 출력
    public String getSummary() {

        return "회원: " + member.getName()
                + " (" + member.getMemberType() + ")\n"
                + "주문 상품: " + items.size() + "개\n"
                + "주문 금액: " + getTotalPrice() + "원\n"
                + "할인 금액: "
                + (getTotalPrice() - getFinalPrice()) + "원\n"
                + "최종 결제 금액: " + getFinalPrice() + "원";
    }

    // 주문 상세 정보를 관리하는 중첩 클래스
    private class OrderItem {

        private Product product;
        private int quantity;

        public OrderItem(Product product, int quantity) {
            this.product = product;
            this.quantity = quantity;
        }

        public int getPrice() {
            return product.getPrice() * quantity;
        }
    }
}
