public class Armstrong{
    public static void main(String[] args){
        int num = 153;
        int temp = num;
        int temp2 = num;
        int digits = 0;
        int rev = 0;

        while (temp > 0){
            temp = temp / 10;
            digits += 1;
        }

        for (int i = 1; i <= digits; i++){
            int last = temp2 % 10;
            rev += (int) Math.pow(last, digits);
            temp2 = temp2 / 10;
        }

        if ( num == rev){
            System.out.println("Armstrong");
        }else{
            System.out.println("Not Armstrong");
        }
    }
}