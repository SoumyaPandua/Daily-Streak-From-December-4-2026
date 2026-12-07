// Find the second-largest element in an array.

import java.util.Scanner;
public class ReverseArray{
    public static void main(String[] args){
        int num = 10;
        int[] arr = new int[5];
        Scanner sc = new Scanner(System.in);
        for(int i = 0; i < arr.length; i++){
            System.out.print("Enter the element no. " + i + ": ");
            arr[i] = sc.nextInt();
        }
        
        int largest = arr[0];
        int secondLargest = arr[0];

        for(int i = 0; i < arr.length; i++){
            if(arr[i] > largest){
                secondLargest = largest;
                largest = arr[i];
            }
        }
        if(largest == secondLargest){
            System.out.println("There is all same elements");
        }else{
            System.out.println("Second largest element is: " + secondLargest);
        }
        sc.close();
    }
}