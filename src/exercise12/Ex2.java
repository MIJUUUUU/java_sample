package exercise12;

import java.util.stream.Stream;

public class Ex2 {
    public static void main(String[] args) {
        Stream.of("a1", "a2", "a3") 
                .map(s->s.substring(1)) //1번 인덱스부터 ~뒤에꺼 가져와라 
                .mapToInt(Integer::parseInt) //1 2 3 
                .max() // 1 2 3 
                .ifPresent(System.out::println); 
    }
    
}
