// Count how many even and odd numbers are present in an array.

import java.util.Scanner;
public class CountEvenOdd{
    public static void main(String[] args){
        int[] arr = new int[5];
        Scanner sc = new Scanner(System.in);
        for(int i = 0; i < arr.length; i++){
            System.out.print("Enter the element no. " + i + ": ");
            arr[i] = sc.nextInt();
        }
        
        int totalEven = 0;
        int totalOdd = 0;
        for(int i = 0; i < arr.length; i++){
            if(arr[i] % 2 == 0){
                totalEven++;
            }else {
                totalOdd++;
            }
        }
        System.out.println(totalEven);
        System.out.println(totalOdd);
        sc.close();
    }
}