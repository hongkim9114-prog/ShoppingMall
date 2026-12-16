
package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // 상품과 회원은 처음에 비어 있음
        List<Product> products = new ArrayList<>();
        List<Member> members = new ArrayList<>();

        Cart<Product> cart = new Cart<>();
        OrderService orderService = new OrderService();

        // 상품 번호 자동 증가
        int nextProductId = 1;

        boolean running = true;

        while (running) {

            System.out.println("\n===== 쇼핑몰 프로그램 =====");
            System.out.println("1. 상품 목록");
            System.out.println("2. 상품 등록");
            System.out.println("3. 상품 삭제");
            System.out.println("4. 신규 회원 등록");
            System.out.println("5. 회원 목록");
            System.out.println("6. 상품 검색");
            System.out.println("7. 장바구니 담기");
            System.out.println("8. 장바구니 조회");
            System.out.println("9. 장바구니 상품 제거");
            System.out.println("10. 주문 및 결제");
            System.out.println("11. 주문 내역 확인");
            System.out.println("0. 프로그램 종료");

            System.out.print("메뉴 선택: ");

            try {

                int menu = Integer.parseInt(scanner.nextLine());

                switch (menu) {

                    // 1. 상품 목록
                    case 1:

                        if (products.isEmpty()) {
                            System.out.println("등록된 상품이 없습니다.");
                            break;
                        }

                        System.out.println("\n===== 상품 목록 =====");

                        for (Product product : products) {
                            System.out.println(product);
                        }

                        break;


                    // 2. 상품 등록
                    case 2:

                        System.out.print("상품 이름: ");
                        String productName = scanner.nextLine().trim();

                        if (productName.isEmpty()) {
                            throw new ShopException(
                                    "상품 이름을 입력해주세요."
                            );
                        }

                        System.out.print("상품 가격: ");
                        int productPrice =
                                Integer.parseInt(scanner.nextLine());

                        if (productPrice <= 0) {
                            throw new ShopException(
                                    "가격은 0원보다 커야 합니다."
                            );
                        }

                        Product newProduct = new Product(
                                nextProductId,
                                productName,
                                productPrice
                        );

                        products.add(newProduct);

                        System.out.println("상품 등록이 완료되었습니다.");
                        System.out.println(newProduct);

                        nextProductId++;

                        break;


                    // 3. 상품 삭제
                    case 3:

                        if (products.isEmpty()) {
                            System.out.println("삭제할 상품이 없습니다.");
                            break;
                        }

                        System.out.println("\n===== 상품 목록 =====");

                        for (Product product : products) {
                            System.out.println(product);
                        }

                        System.out.print("삭제할 상품 번호: ");

                        int deleteId =
                                Integer.parseInt(scanner.nextLine());

                        Product deleteProduct = null;

                        for (Product product : products) {

                            if (product.getId() == deleteId) {
                                deleteProduct = product;
                                break;
                            }
                        }

                        if (deleteProduct == null) {
                            throw new ShopException(
                                    "존재하지 않는 상품입니다."
                            );
                        }

                        // 장바구니에 담긴 상품인지 확인
                        boolean existsInCart = false;

                        for (Product product : cart.getItems()) {

                            if (product.getId() == deleteId) {
                                existsInCart = true;
                                break;
                            }
                        }

                        if (existsInCart) {
                            throw new ShopException(
                                    "장바구니에 담긴 상품은 삭제할 수 없습니다."
                            );
                        }

                        products.remove(deleteProduct);

                        System.out.println("상품이 삭제되었습니다.");

                        break;


                    // 4. 신규 회원 등록
                    case 4:

                        System.out.print("회원 이름: ");
                        String name = scanner.nextLine().trim();

                        if (name.isEmpty()) {
                            throw new ShopException(
                                    "이름을 입력해주세요."
                            );
                        }

                        System.out.println("1. 일반 회원");
                        System.out.println("2. VIP 회원");
                        System.out.print("회원 유형 선택: ");

                        int type =
                                Integer.parseInt(scanner.nextLine());

                        Member newMember;

                        if (type == 1) {

                            newMember = new GeneralMember(name);

                        } else if (type == 2) {

                            newMember = new VIPMember(name);

                        } else {

                            throw new ShopException(
                                    "잘못된 회원 유형입니다."
                            );
                        }

                        members.add(newMember);

                        System.out.println("회원 등록이 완료되었습니다.");

                        break;


                    // 5. 회원 목록
                    case 5:

                        if (members.isEmpty()) {
                            System.out.println("등록된 회원이 없습니다.");
                            break;
                        }

                        System.out.println("\n===== 회원 목록 =====");

                        for (int i = 0; i < members.size(); i++) {

                            System.out.println(
                                    (i + 1) + ". " + members.get(i)
                            );
                        }

                        break;


                    // 6. 상품 검색
                    case 6:

                        if (products.isEmpty()) {
                            System.out.println("검색할 상품이 없습니다.");
                            break;
                        }

                        System.out.print("검색할 상품명: ");
                        String keyword = scanner.nextLine();

                        List<Product> searchResult =
                                orderService.searchProduct(
                                        products, keyword
                                );

                        if (searchResult.isEmpty()) {

                            System.out.println("검색 결과가 없습니다.");

                        } else {

                            System.out.println("\n===== 검색 결과 =====");

                            searchResult.forEach(System.out::println);
                        }

                        break;


                    // 7. 장바구니 담기
                    case 7:

                        if (products.isEmpty()) {
                            System.out.println("등록된 상품이 없습니다.");
                            break;
                        }

                        System.out.println("\n===== 상품 목록 =====");

                        for (Product product : products) {
                            System.out.println(product);
                        }

                        System.out.print("담을 상품 번호: ");

                        int productId =
                                Integer.parseInt(scanner.nextLine());

                        Product selectedProduct = null;

                        for (Product product : products) {

                            if (product.getId() == productId) {
                                selectedProduct = product;
                                break;
                            }
                        }

                        if (selectedProduct == null) {
                            throw new ShopException(
                                    "존재하지 않는 상품입니다."
                            );
                        }

                        cart.add(selectedProduct);

                        System.out.println("장바구니에 담았습니다.");

                        break;


                    // 8. 장바구니 조회
                    case 8:

                        if (cart.isEmpty()) {
                            System.out.println("장바구니가 비어 있습니다.");
                            break;
                        }

                        System.out.println("\n===== 장바구니 =====");

                        int cartTotal = 0;

                        for (int i = 0; i < cart.size(); i++) {

                            Product product =
                                    cart.getItems().get(i);

                            System.out.println(
                                    (i + 1) + ". "
                                            + product.getName()
                                            + " - "
                                            + product.getPrice() + "원"
                            );

                            cartTotal += product.getPrice();
                        }

                        System.out.println("--------------------");
                        System.out.println(
                                "상품 개수: " + cart.size() + "개"
                        );
                        System.out.println(
                                "총 금액: " + cartTotal + "원"
                        );

                        break;


                    // 9. 장바구니 상품 제거
                    case 9:

                        if (cart.isEmpty()) {
                            System.out.println("장바구니가 비어 있습니다.");
                            break;
                        }

                        System.out.println("\n===== 장바구니 =====");

                        for (int i = 0; i < cart.size(); i++) {

                            Product product =
                                    cart.getItems().get(i);

                            System.out.println(
                                    (i + 1) + ". "
                                            + product.getName()
                                            + " - "
                                            + product.getPrice() + "원"
                            );
                        }

                        System.out.print("제거할 상품 번호: ");

                        int cartIndex =
                                Integer.parseInt(scanner.nextLine());

                        if (cartIndex < 1 ||
                                cartIndex > cart.size()) {

                            throw new ShopException(
                                    "잘못된 장바구니 번호입니다."
                            );
                        }

                        Product removedProduct =
                                cart.getItems().get(cartIndex - 1);

                        cart.remove(cartIndex - 1);

                        System.out.println(
                                removedProduct.getName()
                                        + " 상품을 장바구니에서 제거했습니다."
                        );

                        break;


                    // 10. 주문 및 결제
                    case 10:

                        if (cart.isEmpty()) {
                            throw new ShopException(
                                    "장바구니가 비어 있습니다."
                            );
                        }

                        if (members.isEmpty()) {
                            throw new ShopException(
                                    "먼저 회원 등록을 해주세요."
                            );
                        }

                        System.out.println("\n===== 회원 선택 =====");

                        for (int i = 0; i < members.size(); i++) {

                            System.out.println(
                                    (i + 1) + ". " + members.get(i)
                            );
                        }

                        System.out.print("주문할 회원 번호: ");

                        int memberIndex =
                                Integer.parseInt(scanner.nextLine());

                        if (memberIndex < 1 ||
                                memberIndex > members.size()) {

                            throw new ShopException(
                                    "잘못된 회원 번호입니다."
                            );
                        }

                        Member selectedMember =
                                members.get(memberIndex - 1);

                        Order order = new Order(selectedMember);

                        for (Product product : cart.getItems()) {

                            order.addItem(product, 1);
                        }

                        System.out.println("\n===== 주문 정보 =====");
                        System.out.println(order.getSummary());

                        System.out.println("\n결제 방법을 선택하세요.");
                        System.out.println("1. 카드 결제");
                        System.out.println("2. 현금 결제");
                        System.out.print("선택: ");

                        int paymentType =
                                Integer.parseInt(scanner.nextLine());

                        Payment payment;

                        if (paymentType == 1) {

                            payment = new CardPayment();

                        } else if (paymentType == 2) {

                            payment = new CashPayment();

                        } else {

                            throw new ShopException(
                                    "잘못된 결제 방식입니다."
                            );
                        }

                        System.out.print(
                                "결제하시겠습니까? (1: 예, 2: 아니오): "
                        );

                        int confirm =
                                Integer.parseInt(scanner.nextLine());

                        if (confirm == 1) {

                            payment.pay(order.getFinalPrice());

                            String summary = order.getSummary();

                            FileManager.saveOrder(summary);

                            Thread notification = new Thread(
                                    new NotificationTask(
                                            "주문이 정상적으로 완료되었습니다."
                                    )
                            );

                            notification.start();

                            cart.clear();

                        } else {

                            System.out.println("결제가 취소되었습니다.");
                        }

                        break;


                    // 11. 주문 내역 확인
                    case 11:

                        FileManager.readOrders();

                        break;


                    // 0. 프로그램 종료
                    case 0:

                        running = false;

                        System.out.println("프로그램을 종료합니다.");

                        break;


                    default:

                        System.out.println("잘못된 메뉴입니다.");
                }

            } catch (NumberFormatException e) {

                System.out.println("숫자를 입력해주세요.");

            } catch (ShopException e) {

                System.out.println("오류: " + e.getMessage());
            }
        }

        scanner.close();
    }
}
