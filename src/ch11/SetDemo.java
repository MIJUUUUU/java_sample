package ch11;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;
import java.util.TreeSet;

public class SetDemo {
    public static void main(String[] args){
        Set<String> set = Set.of("사과", "바나나", "수박", "망고");
        HashSet<String> hash = new HashSet<>(set);//불변객체라서 수정가능하게 다시 만들어주기

        hash.add("오렌지"); //자리 랜덤으로 들어감
        System.out.println(hash);

        hash.add("오렌지"); //중복이라 그대로 / 중복불가
        System.out.println(hash);

        System.out.println(hash.contains("사과"));//contains -> 있으면 true

        TreeSet<String> tree = new TreeSet<>(set);
        System.out.println(tree.higher("바나나")); 
        System.out.println(tree.lower("바나나")); 

        System.out.println(tree.higher("사과")); 
        System.out.println(tree.higher("망고")); 






    }
}