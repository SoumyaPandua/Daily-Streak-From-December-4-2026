public class GCD{
    public static void main(String[] args){
        int num1 = 10;
        int num2 = 15;
        int gcd = 1;
        for (int i = 1; i <= num2; i++){
            for (int j = 1; j <= num1; j++){
                if (i == j && num1 % i == 0 && num2 % i == 0){
                    gcd = i;
                }
            }
        }
        System.out.println("GCD: " + gcd);
    }
}