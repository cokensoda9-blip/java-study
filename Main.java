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
/* 
import java.util.*;

public class Main {
    public static boolean pairSumFast(int[] arr, int target) {
        if(arr == null || arr.length == 0) return false;
        
        HashSet<Integer> s = new HashSet<>(); // 중복 안들어감
        for(int x : arr) { //반복문 1개 O1
            int complement = target - x;
            if(s.contains(complement)) return true; //hashset 인덱스접근 O1 ? 이러면 n제곱 꼴 아닌지
            s.add(x);
        }
        
        return false;
    }

    public static boolean pairSumSlow(int[] arr, int target) {
        if(arr == null || arr.length == 0) return false;
        
        for(int i=0; i<arr.length; i++) { // 제곱(반복문안 반복문)
            for(int j=i+1; j<arr.length; j++) {
                if(arr[i] + arr[j] == target) return true;
            }
        }

        return false;
    }
    public static void main(String[] args) {
        System.out.println(pairSumFast(new int[]{2, 7, 11, 15}, 9));  // 기대: true (2+7)
        System.out.println(pairSumFast(new int[]{3, 1, 4}, 8));       // 기대: false (4를 두 번 쓸 수 없음)
        System.out.println(pairSumFast(new int[]{4, 4}, 8));          // 기대: true (서로 다른 위치의 4)
        System.out.println(pairSumFast(new int[]{5}, 10));            // 기대: false (원소가 하나)
        System.out.println(pairSumFast(new int[]{}, 0));              // 기대: false (빈 배열)

        System.out.println(pairSumSlow(new int[]{2, 7, 11, 15}, 9));  // 기대: true (2+7)
        System.out.println(pairSumSlow(new int[]{3, 1, 4}, 8));       // 기대: false (4를 두 번 쓸 수 없음)
        System.out.println(pairSumSlow(new int[]{4, 4}, 8));          // 기대: true (서로 다른 위치의 4)
        System.out.println(pairSumSlow(new int[]{5}, 10));            // 기대: false (원소가 하나)
        System.out.println(pairSumSlow(new int[]{}, 0));              // 기대: false (빈 배열)
    }
}*/
/*
import java.util.Comparator;
import java.util.function.*;
public class Main {
    public static void main(String[] args) {
        Function<String, Integer> len = s -> s.length();
        Function<Integer, Integer> twice = x -> x * 2;

        len.andThen(twice).apply("abc");
        twice.compose(len).apply("abc");

        Comparator<String> byLenThenAlpha = Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder());
        Comparator<Tx> byAmountDesc = Comparator.comparingInt(Tx::getAmount).reversed();
    }
}*/

/*
인터페이스	메서드	모양	한 줄 설명	예
Predicate<T>	boolean test(T t)	T → boolean	조건 검사	w -> w.isEmpty()
Function<T, R>	R apply(T t)	T → R	변환	w -> w.length()
Consumer<T>	void accept(T t)	T → (없음)	받아서 쓰기만 함	w -> System.out.println(w)
Supplier<T>	T get()	(없음) → T	만들어서 줌	() -> new ArrayList<>()

종류	메서드 참조	같은 뜻의 람다
① static 메서드	Integer::parseInt	s -> Integer.parseInt(s)
② 특정 객체의 메서드	System.out::println	x -> System.out.println(x)
③ 받은 객체 자신의 메서드	String::length	s -> s.length()
④ 생성자	ArrayList::new	() -> new ArrayList<>()
*/
/*
import java.util.*;
import java.util.function.*;

public class Main {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>(List.of("kim", "lee", "park"));

        Predicate<String> shortName = s -> s.length() <= 3;
        System.out.println(shortName.test("kim"));
        System.out.println(shortName.negate().test("kim"));

        Function<String, String> upper = String::toUpperCase;
        Function<String, String> tag = s -> "<" + s + ">";
        System.out.println(upper.andThen(tag).apply("kim"));
        System.out.println(upper.compose(tag).apply("kim"));

        Consumer<String> printer = System.out::println;

        names.forEach(printer);

        Supplier<List<String>> maker = ArrayList::new;

        List<String> fresh = maker.get();
        System.out.println(fresh.isEmpty());
        names.removeIf(shortName);
        System.out.println(names);
    }
}*/
/*
import java.util.*;
import java.util.function.*;

public class Main {
    static int countIf(List<String> words, Predicate<String> rule) {
        if(rule == null || words == null)
            throw new IllegalArgumentException("argument is null");
        
        int count = 0;
        for (String word : words) {
            if(rule.test(word)) count++;
        }
        return count;
    }
    public static void main(String[] args) {
        List<String> words = Arrays.asList("apple", "", "avocado", null, "kiwi", " ", "ant", "banana");
        Predicate<String> notNull = Objects::nonNull;                        // 예시: static 메서드 참조 (null이 아니면 true)
        Predicate<String> isBlankRef = String::isBlank;    // TODO: 공백만 있거나 비었는지 (메서드 참조로)
        Predicate<String> startsWithA = s -> s.toLowerCase().startsWith("a");   // TODO: 대소문자 상관없이 "a"로 시작
        Predicate<String> isLong = s -> s.length() >= 5;        // TODO: 길이 5 이상

        System.out.println(countIf(words, notNull.and(startsWithA)));                 // 3  (apple, Avocado, ant)
        System.out.println(countIf(words, notNull.and(isLong)));                      // 3  (apple, Avocado, banana)
        System.out.println(countIf(words, notNull.and(startsWithA).and(isLong)));     // 2  (apple, Avocado)
        System.out.println(countIf(words, notNull.and(startsWithA.or(isLong))));      // 4  (apple, Avocado, ant, banana)
        System.out.println(countIf(words, notNull.and(isBlankRef.negate())));         // 5  (null, "", 공백 제외)
        System.out.println(countIf(words, notNull.negate()));                         // 1  (null 하나)
        System.out.println(countIf(new ArrayList<>(), notNull));                      // 0  (빈 목록)

        try {                                                                        // 순서를 바꾸면?
            countIf(words, startsWithA.and(notNull));                                // 검사 순서가 거꾸로
        } catch (NullPointerException e) {                                          // null이 startsWithA에 먼저 들어감
            System.out.println("Error: null reached startsWithA");                   // Error: null reached startsWithA
        }
        try {                                                                        // 예외 확인
            countIf(words, null);                                                    // 규칙이 null
        } catch (IllegalArgumentException e) {                                      // 잡으면
            System.out.println("Error: " + e.getMessage());                         // Error: argument is null
        }
    }
}*/
/*
import java.util.*;                                                          // List, ArrayList, Arrays, Comparator 사용
import java.util.function.*;                                                 // Function 사용

class Tx {                                                                // 거래 클래스
    private final String name;                                            // 거래 이름
    private final int amount;                                             // 금액 (입금은 양수, 출금은 음수)

    Tx(String name, int amount) { this.name = name; this.amount = amount; } // 생성자
    String getName() { return name; }                                     // 이름 반환
    int getAmount() { return amount; }                                    // 금액 반환
}

public class Main {                                                          // 실행용 클래스
    static <T, R> List<R> mapAll(List<T> list, Function<T, R> f) {
        if(list == null || f == null)
            throw new IllegalArgumentException("Argument is null");
        
        List<R> result = new ArrayList<>();
        for(T t : list) {
            if(t == null) {
                result.add(null);
                continue;
            }
            result.add(f.apply(t));
        }

        return result;
    }

    public static void main(String[] args) {                                 // 프로그램 시작점
        // --- (a) mapAll ---
        System.out.println(mapAll(Arrays.asList("apple", "", null, "ant"), String::length)); // [5, 0, null, 3]
        System.out.println(mapAll(List.of("1", "20", "300"), Integer::parseInt));           // [1, 20, 300]

        Function<String, Integer> len = String::length;                       // 문자열 → 길이
        Function<Integer, Integer> twice = x -> x * 2;                        // 숫자 → 두 배
        System.out.println(mapAll(List.of("ab", "cde"), len.andThen(twice)));  // [4, 6]
        System.out.println(mapAll(new ArrayList<String>(), len));             // [] (빈 목록)

        try {                                                                 // 변환 중 예외는?
            mapAll(List.of("12", "3x"), Integer::parseInt);                   // "3x"는 숫자가 아님
        } catch (NumberFormatException e) {                                  // parseInt가 던진 예외가 그대로 올라옴
            System.out.println("Error: not a number");                        // Error: not a number
        }
        try {                                                                 // 예외 확인
            mapAll(List.of("a"), null);                                       // 변환 함수가 null
        } catch (IllegalArgumentException e) {                               // 잡으면
            System.out.println("Error: " + e.getMessage());                  // Error: argument is null
        }

        // --- (b) Comparator 조합 ---
        Comparator<String> byLenThenAlpha = Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder());  // TODO: 길이 오름차순, 같으면 사전순
        List<String> ws = new ArrayList<>(List.of("banana", "kiwi", "apple", "fig", "plum")); // 바꿀 수 있는 리스트
        ws.sort(byLenThenAlpha);                                              // 정렬
        System.out.println(ws);                                               // [fig, kiwi, plum, apple, banana]

        Comparator<Tx> byAmountDesc = Comparator.comparingInt(Tx::getAmount).reversed();        // TODO: 금액 내림차순
        List<Tx> txs = new ArrayList<>(List.of(                               // 아주 큰 금액이 섞인 거래
            new Tx("coffee", -5_000),                                         // 출금
            new Tx("salary", 2_000_000_000),                                  // 아주 큰 입금
            new Tx("rent", -500_000_000),                                     // 아주 큰 출금
            new Tx("bonus", 300_000)));                                       // 입금
        txs.sort(byAmountDesc);                                               // 정렬
        System.out.println(mapAll(txs, Tx::getName));                         // [salary, bonus, coffee, rent] (방금 만든 mapAll 재사용)
    }
}*/

import java.util.*;                                                         // List, ArrayList 사용
import java.util.function.*;                                                // Predicate, Function 사용

class Member {                                                              // 회원 클래스
    private final String name;                                              // 이름
    private final int lastLoginDays;                                        // 마지막 로그인 후 지난 일수

    Member(String name, int lastLoginDays) { this.name = name; this.lastLoginDays = lastLoginDays; } // 생성자
    String getName() { return name; }                                       // 이름 반환
    int getLastLoginDays() { return lastLoginDays; }                        // 일수 반환
}

public class Main {                                                         // 실행용 클래스
    static int cleanUp(List<Member> members) {                              // AI가 짠 코드
        Predicate<Member> dormant = m -> m.getLastLoginDays() > 365;        // 휴면 조건
        int before = members.size();                                        // 제거 전 인원
        members.removeIf(dormant.negate());                                 // 휴면 회원 제거
        Function<String, String> upper = String::toUpperCase;               // 대문자로
        Function<String, String> vip = s -> "vip-" + s;                     // 접두어 붙이기
        members.forEach(m -> System.out.println(upper.compose(vip).apply(m.getName()))); // 남은 회원 출력
        return before - members.size();                                     // 제거한 수
    }

    public static void main(String[] args) {                                // 프로그램 시작점
        List<Member> ms = new ArrayList<>(List.of(                          // 바꿀 수 있는 리스트
            new Member("kim", 10),                                          // 활동 회원
            new Member("lee", 365),                                         // 딱 365일: 휴면이어야 함
            new Member("park", 400),                                        // 휴면
            new Member("choi", 0)));                                        // 오늘 로그인
        System.out.println(cleanUp(ms));                                    // 기대: vip-KIM, vip-CHOI 출력 후 2
        System.out.println(ms.size());                                      // 기대: 2

        System.out.println(cleanUp(new ArrayList<>()));                     // 기대: 출력 없이 0 (빈 목록)
        System.out.println(cleanUp(new ArrayList<>(List.of(new Member("solo", 365))))); // 기대: 출력 없이 1 (전원 휴면)

        try {                                                               // 바꿀 수 없는 리스트
            cleanUp(List.of(new Member("x", 500)));                         // removeIf가 거절해야 함
        } catch (UnsupportedOperationException e) {                         // 잡으면
            System.out.println("Error: immutable list");                    // Error: immutable list
        }
    }
}