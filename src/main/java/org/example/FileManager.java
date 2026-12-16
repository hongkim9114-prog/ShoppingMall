
package org.example;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class FileManager {

    private static final Path FILE_PATH = Path.of("order.txt");

    // 주문 내역 저장
    public static void saveOrder(String content) {

        try {

            Files.writeString(
                    FILE_PATH,
                    content + "\n--------------------\n",
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND
            );

            System.out.println("주문 내역이 저장되었습니다.");

        } catch (IOException e) {

            System.out.println("파일 저장 실패: " + e.getMessage());
        }
    }

    // 주문 내역 읽기
    public static void readOrders() {

        try {

            if (!Files.exists(FILE_PATH)) {
                System.out.println("저장된 주문 내역이 없습니다.");
                return;
            }

            String content = Files.readString(FILE_PATH);

            System.out.println("\n===== 주문 내역 =====");
            System.out.println(content);

        } catch (IOException e) {

            System.out.println("파일 읽기 실패: " + e.getMessage());
        }
    }
}
