// Find the intersection of two arrays (common elements).

public class ArrayIntersection{
    public static void main(String[] args){
        int arr[] = {1,2,3,4,5,6};
        int arr2[] = {1,2,3,5,6};
        for(int i = 0; i < arr.length; i++){
            for(int j = 0; j < arr2.length; j++){
                if (arr[i] == arr2[j]){
                    System.out.print(arr[i] + " ");
                }
            }
        }
    }
}