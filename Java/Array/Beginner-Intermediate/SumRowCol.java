// Calculate the sum of each row and each column separately.

import java.util.Scanner;
public class SumRowCol{
    public static void main(String[] args){
        int arr[][] = new int[3][3];
        Scanner sc = new Scanner(System.in);
        for(int i = 0; i < arr.length; i++){
            for(int j = 0; j < arr[i].length; j++){
                System.out.print("Enter number: ");
                arr[i][j] = sc.nextInt();
            }
            System.out.println();
        }

        for(int i = 0; i < arr.length; i++){
            int sum = 0;
            for(int j = 0; j < arr[i].length; j++){
                sum += arr[i][j];
            }
            System.out.println("Sum of row " + i + " is: " + sum);
        }

        for(int i = 0; i < arr.length; i++){
            int sum = 0;
            for(int j = 0; j < arr[i].length; j++){
                sum += arr[j][i];
            }
            System.out.println("Sum of Col " + i + " is: " + sum);
        }
    }
}