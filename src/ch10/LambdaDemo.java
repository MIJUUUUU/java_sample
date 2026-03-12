package ch10;

public class LambdaDemo {
    public static void main(String[] args) {
       //람다 => 익명클래스로 만든 익명객체(메서드)
         //람다식 => (매개변수) -> {실행문}
        Object o = new Object() { // 익명 클래스 선언
            int max(int a, int b) { // 메서드 선언
                return a > b ? a : b; // a와 b 중에서 큰 값을 반환하는 메서드
            }

        };
        // o.max(10,20); // 익명 객체의 메서드 호출
        FuncInterface f = new FuncInterface() {
            @Override
            public int max(int a, int b) { // 추상 메서드 구현
                return a > b ? a : b; // a와 b 중에서 큰 값을 반환하는 메서드
            }
        };

        System.out.println(f.max(10, 20));
        System.out.println(f.max(10, 5));

        FuncInterface f1 = (a,b) -> a>b ? a:b; // (a, b) -> a > b ? a : b; // 람다식으로 구현;
            System.out.println(f1.max(10, 20));
            System.out.println(f1.max(10, 5));

    }

    
}
//함수형 인터페이스 => 추상메서드 단 하나만을 가지는 인터페이스 
@FunctionalInterface // 함수형 인터페이스 선언
interface FuncInterface{
    int max(int a, int b); // 추상 메서드 선언
} // Function type의 인터페이스 


