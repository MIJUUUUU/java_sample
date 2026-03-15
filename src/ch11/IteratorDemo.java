package ch11;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;


public class IteratorDemo {
        public static void main(String[] args) {
        //SOLID의 원칙중 DIP(Dependency Inversion Principle)을 지키지 않은 예제
            // ArrayList<Integer> list = new ArrayList<>();
            // // LinkedList<Integer> list = new LinkedList<>()
            // list.addFirst(10);
            // list.addFirst(20);
            // list.addFirst(30);

            // System.out.println(list);

        
        //SOLID의 원칙중 DIP(Dependency Inversion Principle)을 지킨 예
        // Collection<String> list = new LinkedList<>();
        Collection<String> list = new ArrayList<>(); //결합도 낮춤
        list.add("a");
        list.add("b");
        list.add("c");
        System.out.println(list);

        Collection<String> list1 = Arrays.asList("다람쥐","개구리","나비");

        Iterator<String> iterator = list1.iterator();

        while(iterator.hasNext()){ //다음 데이터 있으면
            System.out.println(iterator.next());//다음 데이터 가져와
        }//for each도 iterator 사용 / 컬렉션 데이터를 하나씩 순회하는 객체

        iterator = list1.iterator();
        System.out.println(iterator.next());


        }
    
}
