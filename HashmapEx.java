import java.util.HashMap;
import java.util.Map;
public class HashmapEx{
    public static void main(String[] args){
        Map<Integer,String> map=new HashMap<>();
        map.put(101,"Alice");
        map.put(102,"Sahith");
        map.put(103,"sahilvi");
        System.out.println(map.keySet());
        System.out.println(map.values());
        System.out.println(map.containsKey(102));
        System.out.println(map.containsKey("sahith"));
        System.out.println(map.get(103));

        //traverse methods
        for(Integer i: map.keySet()){
            System.out.println(i+"->"+map.get(i));
        }

        //2.Using entryset()
        for(Map.Entry<Integer,String> entry:map.entrySet()){
            System.out.println(entry.getKey()+"->"+entry.getValue());
        }
    }
}