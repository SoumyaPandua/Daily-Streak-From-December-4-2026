public class ArmstrongNumber{
    public static void main(String[] args){

        for(int i = 1; i <= 1000; i++){
            int temp = i;
            int temp2 = i;
            int digits = 0;
            int sum = 0;

            while (temp > 0){
                temp = temp / 10;
                digits += 1;
            }

            while (temp2 > 0){
                int last = temp2 % 10;
                sum += (int) Math.pow(last, digits);
                temp2 = temp2 / 10;
            }

            if ( i == sum ){
                System.out.println(i);
            }
        }
    }
}