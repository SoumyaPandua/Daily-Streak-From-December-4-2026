// Find the sum and average of all elements in an array.

import java.util.Scanner;
public class SumAvg{
    public static void main(String[] args){
        int[] arr = new int[5];
        Scanner sc = new Scanner(System.in);
        for(int i = 0; i < arr.length; i++){
            System.out.print("Enter the element no. " + i + ": ");
            arr[i] = sc.nextInt();
        }
        int sum = 0;
        double avg;
        for(int i = 0; i < arr.length; i++){
            sum += arr[i];
        }
        avg = sum/arr.length;
        System.out.println("The sum of array is: "+ sum);
        System.out.println("The average of array is: "+ avg);
        sc.close();
    }
}