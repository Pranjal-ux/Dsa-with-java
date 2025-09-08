
public class UserInputInArray {
    public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in);
        // System.out.println("Enter the size of array:");
        // int n = sc.nextInt();
        // int[] arr = new int[n];
        // System.err.println("Enter Element of array");
        // for(int i = 0 ; i < arr.length;i++){
            
        //     arr[i] = sc.nextInt();
        // }
        //  for(int i = 0 ; i < arr.length;i++){
        //     System.out.print(arr[i]+" ");
        // }
        // sc.close();

        int[] arr = {100,64,43,78,23,33,21,19};
        int n = arr.length;
        for(int i = 0 ;i<n;i++){
            if(arr[i]<35){
                System.out.print(arr[i]+" ");
            }
        }
    }
}
