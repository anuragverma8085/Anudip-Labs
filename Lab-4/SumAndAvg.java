import java.util.*;
public class SumAndAvg {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of Array :");
        int size=sc.nextInt();
        int arr[] =new int[size];
        System.out.println("Enter the Elements");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        int sum=0;
        for(int i=0;i<size;i++){
            sum=sum+arr[i];
        }
        double avg=sum/arr.length;
         System.out.println("Sum of Array:"+sum);
         System.out.println("Average :"+avg);


    }
    
}
