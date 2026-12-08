// Remove duplicate elements from an array without using another array.
import java.util.Scanner;
public class DuplicateElem{
    public static void main(String[] args){
        int[] arr = new int[5];
        Scanner sc = new Scanner(System.in);
        for(int i = 0; i < arr.length; i++){
            System.out.print("Enter the element no. " + i + ": ");
            arr[i] = sc.nextInt();
        }

        int size = arr.length;
        
        for(int i = 0; i < size; i++){
            for(int j = i+1; j < size; j++){
                if(arr[i] == arr[j]){
                    for(int k = j; k < size-1; k++){
                        arr[k] = arr[k+1];
                    }
                    size--;
                    j--;
                }
            }
        }
        // Printing unique elements
        System.out.println("Array after removing duplicates:");

        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        sc.close();
    }
}