package ch12;

import java.util.Arrays;
import java.util.IntSummaryStatistics;
import java.util.Random;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class StreamDemo2 {

    public static void main(String[] args){
        int[] ia = {2,3,4,5,7,11,13};
        IntStream is = Arrays.stream(ia);
        IntSummaryStatistics stats = is.summaryStatistics(); 
        System.out.println(stats);
        System.out.println(stats.getAverage() + "," + stats.getSum());
        Stream<Integer> is1 = Stream.of(2,3,4,5,7,11,12);
        IntStream is2 = IntStream.of(2,3,4,5,7,11,12);
        is2.sum();

        String[] sa = {"The", "pen", "is", "mighter", "than", "the", "sword"};
        Stream<String> ss = Arrays.stream(sa); //문자열이라서 sum, average이런거 안뜸

    IntStream is3 = IntStream.iterate(100, i -> i*2);

    IntStream is4 = new Random().ints(0,100);

       // IntStream<Double> ds= Stream.generate(Math::random); 
    Stream<Double> ds= Stream.generate(Math::random); 

    IntStream is5 = IntStream.rangeClosed(1,10);
    }
    
}
