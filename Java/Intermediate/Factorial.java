public class Factorial{
    public static void main(String[] args){
        int num = 5;
        int mul = 1;
        for (int i = 1; i <= num; i++){
            mul *= i;
        }
        System.out.println(mul);
    }
}