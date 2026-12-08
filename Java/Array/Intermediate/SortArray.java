// 	Sort an array in ascending and descending order without using built-in sorting methods.

import java.util.Scanner;
public class SortArray{
    public static void main(String[] args){
        int[] arr = {1,2,3,1,2,3};

        for(int i = 0; i < arr.length - 1; i++){
            for(int j = i + 1; j < arr.length; j++){

                if(arr[i] > arr[j]){
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }

            }
        }

        // for(int i = 0; i < arr.length - 1; i++){
        //     for(int j = i + 1; j < arr.length; j++){
        //         if(arr[i] < arr[j]){
        //             int temp = arr[i];
        //             arr[i] = arr[j];
        //             arr[j] = temp;
        //         }
        //     }
        // }

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        // sc.close();
    }
}