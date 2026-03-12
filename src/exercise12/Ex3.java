package exercise12;

import java.util.List;
import java.util.stream.Stream;

public class Ex3 {
    public static void main(String[] args) {
        //리스트 객체 스트림으로 생성 후 문자열 크기 2인 단어만 출력
        List<String> s1 = List.of("갈매기", "나비", "다람쥐","라마");
        Stream<String> s2 = s1.stream();
        s2.filter(i -> i.length() == 2)
            .forEach(System.out::println);



        
    }
    
}
