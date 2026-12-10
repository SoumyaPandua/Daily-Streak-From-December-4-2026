// Find the transpose of a matrix (convert rows into columns).

import java.util.Scanner;
public class Transpose{
    public static void main(String[] args){
        int arr[][] = new int[3][3];
        int arr2[][] = new int[3][3];
        Scanner sc = new Scanner(System.in);
        for(int i = 0; i < arr.length; i++){
            for(int j = 0; j < arr[i].length; j++){
                System.out.print("Enter number: ");
                arr[i][j] = sc.nextInt();
            }
            System.out.println();
        }

        for(int i = 0; i < arr.length; i++){
            for(int j = 0; j < arr.length; j++){
                arr2[j][i] = arr[i][j];
            }
        }

        for(int i = 0; i < arr2.length; i++){
            for(int j = 0; j < arr2.length; j++){
                System.out.print(arr2[i][j] + " ");
            }
            System.out.println();
        }
    }
}