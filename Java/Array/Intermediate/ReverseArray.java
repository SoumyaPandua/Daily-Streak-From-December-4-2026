// Reverse an array without using another array.

import java.util.Scanner;
public class ReverseArray{
    public static void main(String[] args){
        int num = 10;
        int[] arr = new int[4];
        Scanner sc = new Scanner(System.in);
        for(int i = 0; i < arr.length; i++){
            System.out.print("Enter the element no. " + i + ": ");
            arr[i] = sc.nextInt();
        }
        
        System.out.println("Main array: ");
        for(int i = 0; i < arr.length; i++){
            System.out.println(arr[i]);
        }
        System.out.println("Array after reverse: ");
        for(int i = 0; i < arr.length/2; i++){
            int left = arr[i];
            // int right = arr[arr.length-(i+1)];
            arr[i] = arr[arr.length-(i+1)];
            arr[arr.length-(i+1)] = left;
        }
        for(int i = 0; i < arr.length; i++){
            System.out.println(arr[i]);
        }
        sc.close();
    }
}