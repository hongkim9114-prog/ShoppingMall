
package org.example;

import java.util.ArrayList;
import java.util.List;

public class Cart<T> {

    private List<T> items = new ArrayList<>();

    // 상품 담기
    public void add(T item) {
        items.add(item);
    }

    // 장바구니 목록 가져오기
    public List<T> getItems() {
        return items;
    }

    // 상품 제거
    public void remove(int index) {
        items.remove(index);
    }

    // 장바구니가 비어 있는지 확인
    public boolean isEmpty() {
        return items.isEmpty();
    }

    // 장바구니 전체 비우기
    public void clear() {
        items.clear();
    }

    // 장바구니 상품 개수
    public int size() {
        return items.size();
    }
}
