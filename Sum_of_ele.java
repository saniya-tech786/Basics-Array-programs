import java.util.Scanner;
public class Sum_of_ele {
    public static void main(String[] args) {
       // int[] arr={2,3,4,5};
       Scanner sc=new Scanner(System.in);
        int sum=0;

        int[] arr=new int[6];
        for(int i=0;i<arr.length;i++) {
            arr[i]=sc.nextInt();
        }
        
        for(int i=0;i<arr.length;i++) {
            sum=sum+arr[i];
        }
        System.out.println(sum);
    }
    
}
