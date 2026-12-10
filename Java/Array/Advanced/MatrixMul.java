// Perform matrix multiplication on two compatible matrices.

import java.util.Scanner;
public class Transpose{
    public static void main(String[] args){
        int arr[][] = new int[2][2];
        int arr2[][] = new int[2][2];
        int mul[][] = new int[2][2];
        Scanner sc = new Scanner(System.in);
        for(int i = 0; i < arr.length; i++){
            for(int j = 0; j < arr[i].length; j++){
                System.out.print("Enter number: ");
                arr[i][j] = sc.nextInt();
            }
            System.out.println();
        }

        for(int i = 0; i < arr2.length; i++){
            for(int j = 0; j < arr2[i].length; j++){
                System.out.print("Enter number: ");
                arr2[i][j] = sc.nextInt();
            }
            System.out.println();
        }

        for(int i = 0; i < arr.length; i++){
            for(int j = 0; j < arr2[0].length; j++){
                for(int k = 0; k < arr[i].length; k++){
                    mul[i][j] += arr[i][k] * arr2[k][j];
                }
            }
        }

        for(int i = 0; i < mul.length; i++){
            for(int j = 0; j < mul.length; j++){
                System.out.print(mul[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}