
import java.util.HashMap;

class MyCollege{
    int rankNo;

    public MyCollege(int rankNo) {
    this.rankNo = rankNo;
    }   
}
class MyRanking{
    int rank;

    public MyRanking(int rank) {
        this.rank = rank;

    }
    
}

public class HashMapExamp02 {
    public static void main(String[] args) {
        HashMap<Integer,Integer> myMap = new HashMap<>();
        myMap.put(111, 1);
        myMap.put(112, 2);
        myMap.put(114, 3);
        myMap.put(115, 4);
        System.out.println(myMap.get(114));

         HashMap<MyCollege,MyRanking> myMap2 = new HashMap<>();
        myMap2.put(new MyCollege(111),new MyRanking(1));
        myMap2.put(new MyCollege(112),new MyRanking(2));
        myMap2.put(new MyCollege(113),new MyRanking(3));
        myMap2.put(new MyCollege(114),new MyRanking(4));
      System.out.println(myMap2.get(new MyCollege(111)));

    }
}
