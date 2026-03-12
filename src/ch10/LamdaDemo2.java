package ch10;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class LamdaDemo2 {

    public static void main(String[] args) {
        List<String> list = Arrays.asList("a", "b", "d", "c");
        System.out.println(list); //오름차순 정렬

        Collections.sort(list);

       System.out.println(list); //내림차순 정렬, Comparator FI의 구현체인 람다를 활용

        Collections.sort(list, new Comparator<String>() {
            @Override
            public int compare(String o1, String o2){
                return o2.compareTo(o1); // 내림차순 정렬
            }
            
        }); //내림차순 정렬, Comparator FI의 구현체인 람다를 활용

         Collections.sort(list, (o1,o2) -> o2.compareTo(o1)); //내림차순 정렬, Comparator FI의 구현체인 람다를 활용 
        System.out.println(list);

        
        Collections.sort(list, (o1,o2) -> o1.compareTo(o2)); //내림차순 정렬, Comparator FI의 구현체인 람다를 활용 
         System.out.println(list); 
    }

}