package exercise12;

import java.util.List;

public class Ex4 {
        public static void main(String[] args) {
            List<String> nation = List.of("서울", "워싱턴", "베이징", "파리", "마드리드", "런던");
            
            nation.stream()
                    .sorted()
                    .findFirst()
                    .ifPresent(System.out::println);

            
            
        }
}
