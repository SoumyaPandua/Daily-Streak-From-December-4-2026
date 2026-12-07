// Find the largest and smallest elements in an array.

import java.util.Scanner;
public class SumAvg{
    public static void main(String[] args){
        int[] arr = new int[5];
        Scanner sc = new Scanner(System.in);
        for(int i = 0; i < arr.length; i++){
            System.out.print("Enter the element no. " + i + ": ");
            arr[i] = sc.nextInt();
        }
        int largest = arr[0];
        int smallest = arr[0];
        for(int i = 0; i < arr.length; i++){
            if(arr[i] > largest){
                largest = arr[i];
            }else if(arr[i] < smallest){
                smallest = arr[i];
            }
        }
        System.out.println("The largest element is: " + largest);
        System.out.println("The smallest element is: " + smallest);
        sc.close();
    }
}