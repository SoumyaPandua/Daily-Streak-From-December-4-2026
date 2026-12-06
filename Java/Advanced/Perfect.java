// Check whether a number is a strong number (e.g. 145 = 1! + 4! + 5!).
public class Perfect{
    public static void main(String[] args){
        int num = 145;
        int temp = num;
        int digit;
        int sum = 0;
        while(temp > 0){
            digit = temp % 10;
            int factorial = 1;
            for (int i = 1; i <= digit; i++){
                factorial = factorial * i;
            }
            sum += factorial;
            temp /= 10;
        }
        if(num == sum){
            System.out.println("Perfect");
        }else{
            System.out.println("Not Perfect");
        }
    }
}