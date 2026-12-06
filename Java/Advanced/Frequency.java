// Find the frequency of each digit in a number without using arrays.
public class Frequency{
    public static void main(String[] args){
        int num = 122222345;
        int n = 2;
        int count = 0;
        while(num > 0){
            int digit = num % 10;
            if (digit == n){
                count++;
            }
            num /= 10;
        }
        System.out.println(count);
    }
}