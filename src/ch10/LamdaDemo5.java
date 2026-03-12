package ch10;

import java.util.ArrayList;

public class LamdaDemo5 {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<Integer>(); // ArrayList 객체 생성
        list.add(1); // 리스트에 10 추가
        list.add(2); // 리스트에 20 추가
        list.add(3); // 리스트에 30 추가
        list.add(4); // 리스트에 30 추가


        for(Integer integer : list) {
            System.out.println(integer); // 리스트의 각 요소 출력
        }
        list.forEach(i -> System.out.println(i)); // 람다식을 이용한 리스트의 각 요소 출력
        list.removeIf(i -> i %2 == 0);
        list.forEach(i -> System.out.println(i)); // 람다식을 이용한 리스트의 각 요소 출력
        list.replaceAll(i -> i * 10); //UnaryOperator의 구현체인 람다식
        list.forEach(i -> System.out.println(i)); // 람다식을 이용한 리스트의 각 요소 출력



    
        }
        }
    

