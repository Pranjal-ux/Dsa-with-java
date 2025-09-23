import java.util.HashMap;
public class HashMapExample01{
    public static void main(String[] args) {
        /* */
        HashMap<Integer,String> myMap = new HashMap<>();
        myMap.put(1,"Harry");
        myMap.put(2,"Henry");
        myMap.put(3,"Jian");
        myMap.put(4,"Apna bhai");
        System.out.println(myMap);
        myMap.put(2,"Sunio");
        System.out.println(myMap);
        // Get value

        System.out.println(myMap.get(5));
        System.out.println(myMap.getOrDefault(5, "not present"));
for(Integer key:myMap.keySet()){
    System.out.println("Key ->" + key);
    System.out.println("Value ->" + myMap.get(key));

}
    }
}