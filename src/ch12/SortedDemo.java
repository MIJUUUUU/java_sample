package ch12;

import java.util.Comparator;

public class SortedDemo {
    public static void main(String[] args) {
        System.out.print("국가 이름 순서 : ");
        Nation.nations.stream()
                        .sorted(Comparator.comparing(Nation::getName)
                        ) //Comparator 람다식, Comparator.comparing(비교기준), Comparator.comparing(비교기준).reversed()
                        .forEach(Util::printWithParenthesis); 

                        System.out.print("\n국가 이름 순서 (역순):" );

                        Nation.nations.stream()
                                        .sorted((Comparator.comparing(Nation::getName)).reversed())
                                        .forEach(Util::printWithParenthesis); 
                        
                        System.out.print("\n국가 GDP 순서 : " );
                        Nation.nations.stream()
                                        .sorted((Comparator.comparing(Nation::getGdpRank)).reversed())
                                        .forEach(Util::printWithParenthesis); 
                        
                        System.out.print("\n국가 인구 순서(인구가 많은 나라부터 출력) : " );
                        Nation.nations.stream()
                                        // .sorted(Comparator.comparing((Nation n) -> n.getPopulation()).reversed())
                                        .sorted(Comparator.comparing(Nation::getPopulation).reversed())
                                        .forEach(Util::printWithParenthesis); 


    }
    
}
