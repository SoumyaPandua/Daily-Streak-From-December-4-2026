// Search for a given element in an array and print its index.

import java.util.Scanner;
public class SearchElement{
    public static void main(String[] args){
        int num = 10;
        int[] arr = new int[5];
        Scanner sc = new Scanner(System.in);
        for(int i = 0; i < arr.length; i++){
            System.out.print("Enter the element no. " + i + ": ");
            arr[i] = sc.nextInt();
        }
        
        boolean found = false;
        for(int i = 0; i < arr.length; i++){
            if(arr[i] == num){
                System.out.println("Search element found at index: " + i);
                found = true;
                break;
            }
        }
        if(!found){
                System.out.println("Search element not found");
        }
        sc.close();
    }
}