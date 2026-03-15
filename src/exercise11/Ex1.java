package exercise11;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.stream.Stream;

public class Ex1 {
    	public static void main(String[] args) {

    //프로그래밍 문제 1
    ArrayList<String> list = new ArrayList<>();
    list.add("갈매기");
    list.add("나비");
    list.add("다람쥐");
    list.add("라마");

    for(String animal : list){
        if(animal.length() ==2) {
            System.out.println(animal);
        }
    }
    //스트림으로 풀기
    list.stream()
        .filter(s -> s.length() ==2)
        .forEach(System.out::println);


    
        }
    
}
