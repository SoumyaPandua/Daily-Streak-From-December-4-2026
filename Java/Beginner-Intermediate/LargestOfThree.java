public class LargestOfThree{
    public static void main(String[] args){
        int a = 10;
        int b = 11;
        int c = 12;
        if ((a > b) && (a > c)){
            System.out.println("a is greatest");
        }else if((b > a) && (b > c)){
            System.out.println("b is greatest");
        }else{
            System.out.println("c is greatest");
        }
    }
}