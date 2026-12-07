public class Palindrome{
    public static void main(String[] args){
        int num = 121;
        int temp = num;
        int rev = 0;
        int digit;
        while(temp != 0){
            digit = temp % 10;
            rev = rev * 10 + digit;
            temp = temp / 10;
        }
        System.out.println(num == rev);
    }
}