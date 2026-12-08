// Count the frequency of each element in an array.

import java.util.Scanner;
public class CountTheFreq{
    public static void main(String[] args){
        int num = 10;
        int[] arr = new int[5];
        boolean[] visited = new boolean[5];
        Scanner sc = new Scanner(System.in);
        for(int i = 0; i < arr.length; i++){
            System.out.print("Enter the element no. " + i + ": ");
            arr[i] = sc.nextInt();
        }
        
        for(int i = 0; i < arr.length; i++){
            if(visited[i] == false){
                int count = 0;
                for(int j = 0; j < arr.length; j++){
                    if(arr[i] == arr[j]){
                        count++;
                        visited[j] = true;
                    }
                }
                System.out.println("The occurance of "+arr[i]+" is: "+count);
                count = 0;
            }
        }
        sc.close();
    }
}