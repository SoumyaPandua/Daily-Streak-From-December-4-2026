// Move all zeros to the end of an array while maintaining the order of non-zero elements.

public class MoveZero{
    public static void main(String[] args){
        int[] arr = {0, 5, 0, 3, 8, 0, 2, 4};
        int size = arr.length;
        for(int i = 0; i < size; i++){
            if(arr[i] == 0){
                for(int j = i; j < size-1; j++){
                    arr[j] = arr[j+1];
                }
                arr[size-1] = 0;
                size--;
                i--;
            }
        }

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();

    }
}