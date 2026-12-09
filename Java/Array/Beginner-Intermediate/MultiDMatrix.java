// Declare a 3×3 matrix, take user input and print the matrix.

import java.util.Scanner;
public class MultiDMatrix{
    public static void main(String[] args){
        int arr[][] = new int[3][3];
        Scanner sc = new Scanner(System.in);
        for(int i = 0; i < arr.length; i++){
            for(int j = 0; j < arr.length; j++){
                System.out.print("Enter number: ");
                arr[i][j] = sc.nextInt();
            }
            System.out.println();
        }

        for(int i = 0; i < arr.length; i++){
            for(int j = 0; j < arr.length; j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}