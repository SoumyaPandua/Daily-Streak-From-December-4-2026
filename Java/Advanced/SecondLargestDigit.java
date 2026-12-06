public class SecondLargestDigit{
    public static void main(String[] args){
        int num = 1234765;
        int largest = -1;
        int SecondLargest = -1;
        while(num > 0){
            int digit = num % 10;
            if (digit > largest){
                SecondLargest = largest;
                largest = digit;
            }else if(digit > SecondLargest && digit < largest){
                SecondLargest = digit;
            }
            num = num / 10;
        }
        System.out.println(SecondLargest);
    }
}