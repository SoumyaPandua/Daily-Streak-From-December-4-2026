public class DigitCount{
    public static void main(String[] args){
        int num = 10250;
        int temp = num;
        int digit = 0;
        while (temp != 0){
            temp = temp/10;
            digit ++;
        }
        System.out.println(digit);
    }
}