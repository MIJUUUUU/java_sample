package ch11;

import java.util.Map;
import java.util.Set;
import java.util.Collection;
import java.util.HashMap;


public class MapDemo {
    public static void main(String[] args){
        Map<String, Integer> map = Map.of("사과",3, "바나나",5 ,"딸기",1);//k,v
        System.out.println(map.get("사과"));//불변객체라 set은 안됨
        System.out.println(map.size());
        System.out.println(map.containsKey("망고")); //안에 key 망고있어?

        HashMap<String, Integer> hash = new HashMap<>(map); //map을 가변객체로 생성
        hash.put("망고",10); //키가 없는 경우에는 새로운 key를 추가
        System.out.println(hash);

        hash.put("망고",4); //이미 망고 key 존재하기 때문에 가서 value만 수정
        System.out.println(hash);

        hash.remove("망고"); //key값 망고 삭제
        System.out.println(hash);

        hash.forEach((k,v) -> System.out.println(k + ": " + v));

        Set<String> ketSet= hash.keySet();
        System.out.println(ketSet);

        Collection<Integer> values = hash.values();
        values.forEach(System.out::println);

        Set<Map.Entry <String, Integer>> entrySet = hash.entrySet();
        System.out.println(entrySet);

        for(Map.Entry<String,Integer> e : entrySet){
         e.setValue(e.getValue() + 1);

}


    }
    
}
