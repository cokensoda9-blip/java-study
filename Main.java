/*
import java.util.*;                                                       // List, ArrayList 사용

class Tx {                                                                // 거래 클래스
    private final String name;                                            // 거래 이름
    private final int amount;                                             // 금액 (입금은 양수, 출금은 음수)

    Tx(String name, int amount) { this.name = name; this.amount = amount; } // 생성자
    String getName() { return name; }                                     // 이름 반환
    int getAmount() { return amount; }                                    // 금액 반환
}

public class Main {                                                       // 실행용 클래스
    static List<String> topNames(List<Tx> txs, int n) {                      // 금액 큰 순 상위 n개 이름
        if (txs == null) throw new IllegalArgumentException("txs is null"); // 목록이 없으면 호출한 쪽 실수로 봄
        List<Tx> sorted = new ArrayList<>(txs);                              // ③ 복사본을 만들어 원본을 보호 (List.of여도 정렬 가능)
        sorted.sort((a, b) -> Integer.compare(b.getAmount(), a.getAmount())); // ① 뺄셈 대신 compare, 인자 순서를 바꿔 내림차순
        int  limit = Math.min(Math.max(n, 0), sorted.size());                 // ② 음수 n은 0으로, 개수보다 크면 개수까지만
        List<String> result = new ArrayList<>();                             // 결과는 항상 바꿀 수 있는 ArrayList
        for (int i = 0; i < limit; i++) {                                    // ② <= 가 아니라 < (정확히 limit개)
            result.add(sorted.get(i).getName());                             // 이름만 담기
        }
        return result;                                                      // 결과 반환
}

    public static void main(String[] args) {                              // 프로그램 시작점
        List<Tx> txs = new ArrayList<>(List.of(                           // 원래 순서: coffee, salary, rent, bonus
            new Tx("coffee", -5_000),                                     // 커피 출금
            new Tx("salary", 2_000_000_000),                              // 아주 큰 입금
            new Tx("rent", -500_000_000),                                 // 아주 큰 출금
            new Tx("bonus", 300_000)                                      // 보너스 입금
        ));

        System.out.println(topNames(txs, 2));                             // [salary, bonus]
        System.out.println(txs.get(0).getName());                         // coffee (원본 순서가 바뀌면 안 됨)
        System.out.println(topNames(txs, 10));                            // [salary, bonus, coffee, rent] (n이 개수보다 크면 전부)
        System.out.println(topNames(txs, 0));                             // []
        System.out.println(topNames(new ArrayList<>(), 3));               // [] (빈 목록)
    }
}*/
/*
import java.util.*;

public class Main {
    static boolean hasDuplicateSlow(int[] arr) {
        for(int i=0; i<arr.length; i++) {
            for(int j=i+1; j<arr.length; i++) {
                if(arr[i] == arr[j]) return true;
            }
        }
        return false;
    }

    static boolean hasDuplicateFast(int[] arr) {
        Set<Integer> seen = new HashSet<>();
        for(int x : arr) {
            if(!seen.add(x)) return true;
        }
        return false;
    }

    public static void main(String[] args) {
        
    }
}*/

/*
표기	이름	n = 1,000일 때 대략	예시
O(1)	상수	1	배열 인덱스 접근, HashMap.get
O(log n)로그	10	이진탐색, 균형 잡힌 BST 탐색
O(n)	선형	1,000	배열 한 번 훑기, BFS
O(n log n)		10,000	병합 정렬, Arrays.sort
O(n²)	제곱	1,000,000	이중 for문, 삽입 정렬
O(2ⁿ)	지수	계산 불가 수준	부분집합 전부 만들기
*/

import java.util.*;

public class Main {
    public static boolean pairSum(int[] arr, int target) {
        if(arr.length == 0) return false; 
        
        HashMap<Integer, Integer> s = new HashMap<>();
        for(int i=0; i<arr.length; i++) {
            s.put(arr[i], target);
        }
        for(int i=0; i<arr.length; i++) {
            //s.get(arr[i] + )
        }
        
        for(int i=0; i<arr.length; i++) { // 제곱
            for(int j=0; j<arr.length; j++) {
                if(j == i) continue;
                if(arr[i] + arr[j] == target) return true;
            }
        }

        return false;
    }
    public static void main(String[] args) {
        System.out.println(pairSum(new int[]{2, 7, 11, 15}, 9));  // 기대: true (2+7)
        System.out.println(pairSum(new int[]{3, 1, 4}, 8));       // 기대: false (4를 두 번 쓸 수 없음)
        System.out.println(pairSum(new int[]{4, 4}, 8));          // 기대: true (서로 다른 위치의 4)
        System.out.println(pairSum(new int[]{5}, 10));            // 기대: false (원소가 하나)
        System.out.println(pairSum(new int[]{}, 0));              // 기대: false (빈 배열)
    }
}