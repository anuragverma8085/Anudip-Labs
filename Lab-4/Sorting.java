import java.util.*;
public class Sorting {
     public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of Array :");
        int size=sc.nextInt();
        int arr[] =new int[size];
        System.out.println("Enter the Elements");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        // Bubble Sort
        for(int i=0;i<size-1;i++){
            for(int j=0;j<size-i-1;j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
            System.out.print("Sorted Array:");
            for(int num:arr){
                System.out.print(num+" ");
            }
        
}
}
