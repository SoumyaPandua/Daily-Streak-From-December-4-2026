// g principal, rate and time.
public class SimpleInterest{
    public static void main(String[] args){
        double principal = 10000.00;
        double rate = 10.00;
        double time = 12.00;
        double interest = (principal * rate * time)/100;
        System.out.println(interest);
    }
}