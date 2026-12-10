// Calculate the addition and subtraction of two matrices.

import java.util.Scanner;
public class Transpose{
    public static void main(String[] args){
        int arr[][] = new int[2][2];
        int arr2[][] = new int[2][2];
        int sum[][] = new int[2][2];
        int sub[][] = new int[2][2];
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
            for(int j = 0; j < arr.length; j++){
                sum[i][j] = arr[i][j] + arr2[i][j];
                sub[i][j] = arr[i][j] - arr2[i][j];
            }
        }

        for(int i = 0; i < sum.length; i++){
            for(int j = 0; j < sum.length; j++){
                System.out.print(sum[i][j] + " ");
            }
            System.out.println();
        }

        for(int i = 0; i < sub.length; i++){
            for(int j = 0; j < sub.length; j++){
                System.out.print(sub[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}