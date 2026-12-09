// Find the missing number from an array containing numbers from 1 to N, with exactly one number missing.

import java.util.Scanner;
public class MissingOne{
    public static void main(String[] args){
        int[] arr = new int[5];
        Scanner sc = new Scanner(System.in);
        for(int i = 0; i < arr.length; i++){
            System.out.print("Enter the element no. " + i + ": ");
            arr[i] = sc.nextInt();
        }
        
        int arrLen = arr.length + 1;
        int totalSum = arrLen * (arrLen+1)/2;
        
        int total = 0;
        for(int i = 0; i < arr.length; i++){
            total += arr[i];
        }

        System.out.println(totalSum-total);
    }
}