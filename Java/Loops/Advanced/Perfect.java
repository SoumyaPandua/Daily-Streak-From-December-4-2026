// Print all perfect numbers between 1 and 10,000.
public class Perfect{
    public static void main(String[] args){
        for (int i = 1; i <= 10000; i++){
            int sum = 0;
            for(int j = 1; j <= i/2; j++){
                if (i % j == 0){
                    sum += j;
                }
            }
            if(i == sum){
                System.out.println(i);
            }
        }
    }
}