
package org.example;

public class NotificationTask implements Runnable {

    private String message;

    public NotificationTask(String message) {
        this.message = message;
    }

    @Override
    public void run() {

        System.out.println("\n[주문 알림]");
        System.out.println(message);
        System.out.println("알림 전송이 완료되었습니다.");
    }
}
