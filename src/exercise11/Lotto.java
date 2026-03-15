package exercise11;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Lotto {
    public static void main(String[] args){
        List<Integer> list = new ArrayList<>();
        int count=0;
        

        while(count <6 ) {
            list.add((int)(Math.random() * 46));
            count ++;
        }

        Collections.sort(list);
        System.out.println(list);
    }
}
