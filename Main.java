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
/*
종류	연산	하는 일	받는 것
중간	filter	조건에 맞는 것만 통과	Predicate
중간	map	하나씩 변환	Function
중간	sorted	정렬 (인자 없으면 자연 순서)	Comparator
중간	distinct	중복 제거 (equals 기준)	
중간	limit(n) / skip(n)	앞에서 n개만 / n개 건너뛰기	
최종	toList()	리스트로 모으기	
최종	count()	개수 (long 반환)	
최종	forEach	하나씩 처리	Consumer
최종	anyMatch / allMatch / noneMatch	하나라도 / 전부 / 하나도	Predicate
최종	collect(Collectors.joining(", "))	문자열로 이어 붙이기
*/
/*
public class Main {
    public static void insertionSort(int[] arr) {
        for(int i=1; i<arr.length; i++) { // key 선정
            int key = arr[i];
            int j = i-1;
            while (j>=0 && arr[j] > key) {
                arr[j+1] = arr[j];
                j--;
            }
            arr[j+1] = key;
        }
    }

    public static int insertionSortCount(int[] arr) {
        int shift = 0;
        for(int i=1; i<arr.length; i++) {
            int key = arr[i];
            int j = i-1;
            while (j>=0 && arr[j] > key) {
                arr[j+1] = arr[j];
                shift++;
                j--;
            }
            arr[j+1] = key;
        }
        return shift;
    }
    public static void main(String[] args) {
        int[][] tests = {
            {5, 2, 4, 1},          // 기대: [1, 2, 4, 5]  (기본)
            {},                    // 기대: []            (빈 배열)
            {7},                   // 기대: [7]           (원소 하나)
            {1, 2, 3, 4},          // 기대: [1, 2, 3, 4]  (이미 정렬됨, 최선)
            {4, 3, 2, 1},          // 기대: [1, 2, 3, 4]  (거꾸로, 최악)
            {3, 1, 3, 1},          // 기대: [1, 1, 3, 3]  (중복)
            {0, -5, 2, -5}         // 기대: [-5, -5, 0, 2] (음수, 맨 앞까지 가야 하는 경우)
        };
        for (int[] t : tests) {                                   // 테스트 배열을 하나씩
            insertionSort(t);                                     // 제자리 정렬
            System.out.println(java.util.Arrays.toString(t));     // 정렬 결과 출력
        }
    }
}*/
/*
import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<String> words = List.of("abc", "qwe", "ert");
        List<String> result = words.stream().filter(w -> w.length()>=5).map(String::toUpperCase).toList();

        for(String s : result) {
            System.out.println(s);
        }
    }
}*/
/*
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("pear", null, "apple", "fig", "bannana", "apple");
        List<String> clean = words.stream()
            .filter(Objects::nonNull)
            .distinct()
            .sorted()
            .toList();
        System.out.println(clean);
        System.out.println(words.get(0));

        long longCount = words.stream()
            .filter(Objects::nonNull)
            .filter(w -> w.length() >= 5)
            .count();
        System.out.println(longCount);

        double avg = words.stream()
            .filter(Objects::nonNull)
            .mapToInt(String::length)
            .average()
            .orElse(0.0);
        System.out.printf("%.2f%n", avg);

        String joined = clean.stream()
            .map(String::toUpperCase)
            .collect(Collectors.joining(", "));
        System.out.println(joined);

        System.out.println(clean.stream().anyMatch(w -> w.startsWith("b")));
    }
}*/
/*
import java.util.*;                                                     // List, ArrayList, Arrays, Comparator 사용

class Tx {                                                                // 거래 클래스
    private final String name;                                            // 거래 이름
    private final int amount;                                             // 금액 (입금은 양수, 출금은 음수)

    Tx(String name, int amount) { this.name = name; this.amount = amount; } // 생성자
    String getName() { return name; }                                     // 이름 반환
    int getAmount() { return amount; }                                    // 금액 반환
}

public class Main {                                                     // 실행용 클래스
    static List<String> topNames(List<Tx> txs, int n) {
        if(txs == null) throw new IllegalArgumentException("txs is null");
        if(n < 0) throw new IllegalArgumentException("n is negative");

        List<String> result = txs.stream()
            .filter(Objects::nonNull)
            .sorted(Comparator.comparingInt(Tx::getAmount).reversed())
            .limit(n)
            .map(Tx::getName)
            .toList();
        
        return result;
    }

    public static void main(String[] args) {                            // 프로그램 시작점
        List<Tx> txs = new ArrayList<>(List.of(                         // 원래 순서: coffee, salary, rent, bonus
            new Tx("coffee", -5_000),                                   // 출금
            new Tx("salary", 2_000_000_000),                            // 아주 큰 입금
            new Tx("rent", -500_000_000),                               // 아주 큰 출금
            new Tx("bonus", 300_000)));                                 // 입금

        System.out.println(topNames(txs, 2));                           // [salary, bonus]
        System.out.println(txs.get(0).getName());                       // coffee (원본은 안 바뀜)
        System.out.println(topNames(txs, 10));                          // [salary, bonus, coffee, rent]
        System.out.println(topNames(txs, 0));                           // []
        System.out.println(topNames(List.of(), 3));                     // [] (빈 목록, 바꿀 수 없는 리스트여도 됨)
        System.out.println(topNames(Arrays.asList(new Tx("a", 1), null, new Tx("b", 5)), 5)); // [b, a] (null 무시)

        try {                                                           // 음수 n
            topNames(txs, -1);                                          // 잘못된 개수
        } catch (IllegalArgumentException e) {                         // 잡으면
            System.out.println("Error: " + e.getMessage());            // Error: n is negative
        }
        try {                                                           // null 목록
            topNames(null, 1);                                          // 목록이 없음
        } catch (IllegalArgumentException e) {                         // 잡으면
            System.out.println("Error: " + e.getMessage());            // Error: txs is null
        }
        try {                                                           // 결과를 바꾸려 하면?
            topNames(txs, 2).add("x");                                  // toList() 결과에 추가 시도
        } catch (UnsupportedOperationException e) {                     // 규칙 ③
            System.out.println("Error: immutable result");             // Error: immutable result
        }
    }
}*/
/*
import java.util.*;                                                     // List, ArrayList, Arrays 사용

public class Main {                                                     // 실행용 클래스
    static List<String> cleaned(List<String> words) {
        if(words == null) throw new IllegalArgumentException("words is null");

        List<String> result = words.stream()
            .filter(Objects::nonNull)
            .map(String::trim)
            .filter(w -> !w.isBlank())
            .toList();

        return result;
    }
    
    static long countLong(List<String> words, int minLen) {
        if(minLen < 0) throw new IllegalArgumentException("minLen is negative");
        
        long result = cleaned(words).stream()
            .filter(w -> w.length() >= minLen)
            .count();
        
        return result;
    }

    static double averageLength(List<String> words) {
        double result = cleaned(words).stream()
            .mapToInt(String::length)
            .average().orElse(0.0);

        return result;
    }

    static List<String> uniqueUpper(List<String> words) {
        List<String> result = cleaned(words).stream()
            .map(String::toUpperCase)
            .distinct()
            .sorted()
            .toList();

        return result;
    }

    public static void main(String[] args) {                            // 프로그램 시작점
        List<String> words = Arrays.asList("apple", null, "Banana", "  ", "apple", "kiwi", "APPLE", "fig", " fig "); // null, 공백, 대소문자 중복, 앞뒤 공백 섞임

        System.out.println(countLong(words, 0));                        // 4  (apple, Banana, apple, APPLE)
        System.out.printf("%.2f%n", averageLength(words));              // 4.43  (31 / 7)
        System.out.println(uniqueUpper(words));                         // [APPLE, BANANA, FIG, KIWI]

        List<String> empty = new ArrayList<>();                         // 빈 목록
        System.out.println(countLong(empty, 1));                        // 0
        System.out.printf("%.2f%n", averageLength(empty));              // 0.00 (셀 단어 없음)
        System.out.println(uniqueUpper(empty));                         // []

        List<String> junk = Arrays.asList(null, "   ", "");             // 셀 수 있는 단어가 하나도 없음
        System.out.printf("%.2f%n", averageLength(junk));               // 0.00

        try {                                                           // null 목록
            uniqueUpper(null);                                          // 목록이 없음
        } catch (IllegalArgumentException e) {                         // 잡으면
            System.out.println("Error: " + e.getMessage());            // Error: words is null
        }
    }
}*/

/*
메서드	값이 있으면	비어 있으면
orElse(기본값)	값	기본값
orElseGet(() -> 기본값)	값	람다를 그때 실행한 결과
orElseThrow()	값	NoSuchElementException
orElseThrow(() -> new 예외(...))	값	내가 정한 예외
ifPresent(값 -> ...)	람다 실행	아무것도 안 함
isPresent() / isEmpty()	true / false	false / true
get()	값	NoSuchElementException ("No value present") 쓰지마
*/
/*
import java.util.*;

public class Main {
    static Optional<String> findCity(Map<String, String> cities, String name) {
        return Optional.ofNullable(cities.get(name));
    }
    public static void main(String[] args) {
        Map<String, String> cities = new HashMap<>();
        cities.put("kim", "Seoul");
        cities.put("lee", "Busan");

        System.out.println(findCity(cities, "kim").orElse("unknown"));
        System.out.println(findCity(cities, "park").orElse("unknown"));

        System.out.println(findCity(cities, "lee")
            .map(String::toUpperCase)
            .orElse("unknown"));

        System.out.println(findCity(cities, "kim")
            .filter(c -> c.startsWith("B"))
            .isPresent());

        findCity(cities, "lee").ifPresent(c -> System.out.println("Found: " + c));
        findCity(cities, "park").ifPresent(c -> System.out.println("Found: " + c));

        List<Integer> scores = List.of(70, 95, 88);
        int best = scores.stream().max(Integer::compare).orElse(0);
        System.out.println(best);
    }
}*/
/*
import java.util.*;

class Member {                                                          // 회원 클래스 (그대로 사용)
    private final String id;                                            // 회원 id
    private final String name;                                          // 이름
    private final String email;                                         // 이메일 (없으면 null)

    Member(String id, String name, String email) {                      // 생성자
        this.id = id; this.name = name; this.email = email;             // 필드 저장
    }
    String getId() { return id; }                                       // id 반환
    String getName() { return name; }                                   // 이름 반환
    Optional<String> getEmail() { return Optional.ofNullable(email); }  // 이메일은 없을 수 있으니 Optional로 반환
}

class Registry {
    private final Map<String, Member> members = new HashMap<>();

    public Optional<Member> findById(String id) {
        return Optional.ofNullable(members.get(id));
    }

    public boolean register(Member m) {
        if(m == null || members.containsKey(m.getId())) return false;
    
        members.put(m.getId(), m);
        return true;
    }

    public String nameOrUnknown(String id) {
        return findById(id).map(Member::getName).orElse("unknown");
    }

    public Member getOrThrow(String id) {
        return findById(id).orElseThrow(() -> new NoSuchElementException("No member: " + id));
    }

    public String emailDomain(String id) {
        return findById(id)
                .flatMap(Member::getEmail)
                .filter(w -> w.contains("@"))
                .map(w -> w.substring(w.indexOf("@") + 1))
                .orElse("none");
    }
}

public class Main {
    public static void main(String[] args) {
        Registry r = new Registry();                                    // 빈 명부
        System.out.println(r.register(new Member("m1", "Kim", "kim@school.ac.kr"))); // true
        System.out.println(r.register(new Member("m2", "Lee", null)));  // true (이메일 없음)
        System.out.println(r.register(new Member("m3", "Park", "park-at-mail"))); // true (@ 없는 이메일)
        System.out.println(r.register(new Member("m1", "Dup", "d@x.com"))); // false (중복 id)
        System.out.println(r.register(null));                           // false (null 회원)

        System.out.println(r.findById("m1").isPresent());               // true
        System.out.println(r.findById("x").isPresent());                // false
        System.out.println(r.findById(null).isPresent());               // false (예외 없이)

        System.out.println(r.nameOrUnknown("m1"));                      // Kim
        System.out.println(r.nameOrUnknown("x"));                       // unknown

        System.out.println(r.emailDomain("m1"));                        // school.ac.kr
        System.out.println(r.emailDomain("m2"));                        // none (이메일 없음)
        System.out.println(r.emailDomain("m3"));                        // none (@ 없음)
        System.out.println(r.emailDomain("x"));                         // none (회원 없음)

        System.out.println(r.getOrThrow("m2").getName());               // Lee
        try {                                                           // 없는 회원
            r.getOrThrow("x");                                          // 예외가 나야 함
        } catch (NoSuchElementException e) {                           // 잡으면
            System.out.println("Error: " + e.getMessage());            // Error: no member: x
        }

        try {                                                           // 흔한 실수 1: 빈 상자에서 get()
            r.findById("x").get();                                      // 비어 있는데 꺼냄
        } catch (NoSuchElementException e) {                           // 잡으면
            System.out.println("Error: " + e.getMessage());            // Error: No value present
        }
        try {                                                           // 흔한 실수 2: of에 null
            Optional.of(r.findById("x").map(Member::getName).orElse(null)); // orElse(null)로 꺼낸 null을 of에 넣음
        } catch (NullPointerException e) {                              // of는 null을 거절
            System.out.println("Error: Optional.of(null)");             // Error: Optional.of(null)
        }
    }
}*/
/*
import java.util.*;

class Tx {                                                                // 거래 클래스
    private final String name;                                            // 거래 이름
    private final int amount;                                             // 금액 (입금은 양수, 출금은 음수)

    Tx(String name, int amount) { this.name = name; this.amount = amount; } // 생성자
    String getName() { return name; }                                     // 이름 반환
    int getAmount() { return amount; }                                    // 금액 반환
}

public class Main {
    public static Optional<Tx> largestExpense(List<Tx> txs) {
        if(txs == null) throw new IllegalArgumentException("txs is null");

        Optional<Tx> result = txs.stream()
                .filter(Objects::nonNull)
                .filter(w -> w.getAmount() < 0)
                .min(Comparator.comparingInt(Tx::getAmount));

        return result;
    }
    public static void main(String[] args) {
        List<Tx> txs = new ArrayList<>(Arrays.asList(                             // null이 섞인 거래 목록
            new Tx("coffee", -5_000),                                             // 작은 지출
            null,                                                                 // 무시해야 함
            new Tx("salary", 2_000_000_000),                                      // 입금 (지출 아님)
            new Tx("rent", -500_000_000),                                         // 가장 큰 지출
            new Tx("bonus", 300_000)));                                           // 입금
        System.out.println(largestExpense(txs).map(Tx::getName).orElse("no expense"));          // rent
        System.out.println(largestExpense(List.of(new Tx("gift", 1000))).map(Tx::getName).orElse("no expense")); // no expense (입금만 있음)
        System.out.println(largestExpense(List.of()).isPresent());                // false (빈 목록)
        System.out.println(largestExpense(List.of(new Tx("zero", 0))).isPresent()); // false (0원은 지출이 아님)
        try {                                                                     // null 목록
            largestExpense(null);                                                 // 목록이 없음
        } catch (IllegalArgumentException e) {                                   // 잡으면
            System.out.println("Error: " + e.getMessage());                      // Error: txs is null
        }
    }
}*/
/*
import java.util.*;

class Member {                                                          // 회원 클래스 (그대로 사용)
    private final String id;                                            // 회원 id
    private final String name;                                          // 이름
    private final String email;                                         // 이메일 (없으면 null)

    Member(String id, String name, String email) {                      // 생성자
        this.id = id; this.name = name; this.email = email;             // 필드 저장
    }
    String getId() { return id; }                                       // id 반환
    String getName() { return name; }                                   // 이름 반환
    Optional<String> getEmail() { return Optional.ofNullable(email); }  // 이메일은 없을 수 있으니 Optional로 반환
}

public class Main {
    public static String findEmail(Map<String, Member> members, String id) {
        if(members == null) throw new IllegalArgumentException("ms is null");

        Optional<Member> m = Optional.ofNullable(members.get(id));


        return m.flatMap(Member::getEmail).orElse("none"); //마지막
    }
    public static void main(String[] args) {
        Map<String, Member> ms = new HashMap<>();                              // 회원 저장소
        ms.put("m1", new Member("m1", "Kim", "kim@school.ac.kr"));             // 이메일 있음
        ms.put("m2", new Member("m2", "Lee", null));                           // 이메일 없음
        System.out.println(findEmail(ms, "m1"));                               // 기대: kim@school.ac.kr
        System.out.println(findEmail(ms, "m2"));                               // 기대: none
        System.out.println(findEmail(ms, "x"));                                // 기대: none
    }
}*/
/*
import java.util.*;

record Point(int x, int y) {
    Point {
        if(x < 0 || y < 0) throw new IllegalArgumentException("negative");
    }
    double distanceToOrigin() {
        return Math.sqrt(x*x + y*y);
    }
    static Point origin() { return new Point(0, 0); }
}

public class Main {
    public static void main(String[] args) {
        var a = new Point(3, 4);
        var b = new Point(3, 4);
        System.out.println(a);
        System.out.println(a.x() + ", " + a.y());
        System.out.println(a.equals(b));
        System.out.println(a==b);
        Set<Point> set = new HashSet<>();
        set.add(a);
        set.add(b);
        System.out.println(set.size());
        System.out.println(a.distanceToOrigin());
        System.out.println(Point.origin());
        try {
            new Point(-1, 0);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}*/
/*
import java.util.*;                                                  // List, Set, HashSet 사용

record Tx(String name, int amount) {
    Tx {
        if(name == null || name.isBlank())
            throw new IllegalArgumentException("name is blank");
        name = name.trim();
    }
    
    public boolean isExpense() {
        return amount < 0;
    }

    static Tx expense(String name, int amount) {
        if(amount <= 0) throw new IllegalArgumentException("amount must be positive");
        return new Tx(name, -amount);
    }
}

public class Main {                                                  // 실행용 클래스
    public static void main(String[] args) {                         // 프로그램 시작점
        Tx a = new Tx("coffee", -5000);                              // 일반 생성
        Tx b = new Tx("  coffee ", -5000);                           // 앞뒤 공백이 있는 이름
        System.out.println(a);                                       // Tx[name=coffee, amount=-5000]
        System.out.println(b.name());                                // coffee (trim 됨)
        System.out.println(a.equals(b));                             // true (trim 후 같으니까)
        System.out.println(a == b);                                  // false

        Set<Tx> set = new HashSet<>();                               // 해시셋
        set.add(a);                                                  // a 추가
        set.add(b);                                                  // 같은 거래 b 추가
        System.out.println(set.size());                              // 1

        System.out.println(a.isExpense());                           // true
        System.out.println(new Tx("salary", 100).isExpense());       // false
        System.out.println(new Tx("zero", 0).isExpense());           // false (0은 지출 아님)
        System.out.println(Tx.expense("rent", 500));                 // Tx[name=rent, amount=-500]

        try {                                                        // null 이름
            new Tx(null, 1);                                         // 이름이 없음
        } catch (IllegalArgumentException e) {                      // NPE가 아니라 이 예외여야 함
            System.out.println("Error: " + e.getMessage());         // Error: name is blank
        }
        try {                                                        // 공백 이름
            new Tx("   ", 1);                                        // 공백뿐
        } catch (IllegalArgumentException e) {                      // 잡으면
            System.out.println("Error: " + e.getMessage());         // Error: name is blank
        }
        try {                                                        // 0원 지출
            Tx.expense("x", 0);                                      // 0은 양수가 아님
        } catch (IllegalArgumentException e) {                      // 잡으면
            System.out.println("Error: " + e.getMessage());         // Error: amount must be positive
        }
        try {                                                        // 음수로 지출 생성
            Tx.expense("x", -3);                                     // 이미 음수
        } catch (IllegalArgumentException e) {                      // 잡으면
            System.out.println("Error: " + e.getMessage());         // Error: amount must be positive
        }
    }
}*/

import java.util.*;                                                  // List, ArrayList, Arrays 사용

record Order(String customer, List<String> items) {
    Order {
        if(customer == null || customer.isBlank())
            throw new IllegalArgumentException("customer is null");
        if(items == null)
            throw new IllegalArgumentException("null item");

        Optional.ofNullable(items);

        items = List.copyOf(items);
    }

    public int count() {
        return items.size();
    }

    public Order add(String item) {
        if(item == null)
            throw new IllegalArgumentException("null item");
        
        var it = new ArrayList<>(items);
        it.add(item);
        return new Order(customer, it);
    }
}

public class Main {                                                  // 실행용 클래스
    public static void main(String[] args) {                         // 프로그램 시작점
        List<String> src = new ArrayList<>(List.of("pen", "note"));  // 바꿀 수 있는 원본 리스트
        Order o = new Order("kim", src);                             // 주문 생성
        src.add("hacked");                                           // 바깥에서 원본을 바꿔도
        System.out.println(o.items());                               // [pen, note] (방어적 복사 덕분)
        System.out.println(o.count());                               // 2

        try {                                                        // 꺼낸 리스트를 바꾸려 하면?
            o.items().add("x");                                      // record 안쪽 리스트에 추가 시도
        } catch (UnsupportedOperationException e) {                  // 바꿀 수 없어야 함
            System.out.println("Error: items are read-only");        // Error: items are read-only
        }

        Order o2 = o.add("ink");                                     // 물건 추가 → 새 주문
        System.out.println(o.items());                               // [pen, note] (원본 그대로)
        System.out.println(o2.items());                              // [pen, note, ink]
        System.out.println(o.equals(new Order("kim", List.of("pen", "note")))); // true (내용이 같음)

        try {                                                        // null 리스트
            new Order("kim", null);                                  // 목록 없음
        } catch (IllegalArgumentException e) {                      // 잡으면
            System.out.println("Error: " + e.getMessage());         // Error: items is null
        }
        try {                                                        // null 원소
            new Order("kim", Arrays.asList("a", null));              // null이 섞임 (List.copyOf의 NPE가 아니라 이 예외여야 함)
        } catch (IllegalArgumentException e) {                      // 잡으면
            System.out.println("Error: " + e.getMessage());         // Error: null item
        }
        try {                                                        // null 물건 추가
            o.add(null);                                             // 추가하는 물건이 null
        } catch (IllegalArgumentException e) {                      // 잡으면
            System.out.println("Error: " + e.getMessage());         // Error: null item
        }
        try {                                                        // 공백 고객 이름
            new Order(" ", List.of());                               // 공백뿐
        } catch (IllegalArgumentException e) {                      // 잡으면
            System.out.println("Error: " + e.getMessage());         // Error: customer is blank
        }
    }
}