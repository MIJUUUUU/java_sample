package ch12;

import java.util.ArrayList;
import java.util.List;

public class StreamDemo {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(); 

        for (int i = 0; i<10; i++) {
            list.add(i);
        }
        List<Integer> get5list=new ArrayList<Integer>();
        for (int i = 0; i<list.size(); i++) {
            if(list.get(i) >=5) {
                get5list.add(list.get(i));
            }
        }
        List<Integer> evenlist=new ArrayList<Integer>();
        for (int i = 0; i<get5list.size(); i++) {
            if(get5list.get(i) %2 == 0) {
                evenlist.add(get5list.get(i));
            }
        }
        System.out.println(evenlist);

        list.stream().filter(i -> i >= 5)
                    .filter(i -> i%2 ==0)
                    // .forEach(i -> System.out.println(i));
                    .forEach(System.out::println);

    }
}
