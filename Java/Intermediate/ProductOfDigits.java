public class ProductOfDigits{
    public static void main(String[] args){
        int num = 12345;
        int temp = num;
        int digit;
        int mul = 1;
        while (temp != 0){
            digit = temp % 10;
            mul = mul * digit;
            temp /= 10;
        }
        System.out.println(mul);
    }
}