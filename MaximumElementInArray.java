public class MaximumElementInArray {
    public static void main(String[] args) {
        int[] arr = {10,21,34,66,100,55};
    int max = -1;
    for(int i = 0 ;i<arr.length;i++){
        if(max<arr[i]){
            max = arr[i];  
        }
    }
    System.out.println(max);
    }
}
