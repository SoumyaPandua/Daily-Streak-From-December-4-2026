// Take marks of five subjects and calculate total, percentage and average.
public class Marks{
    public static void main(String[] args){
        double math = 99;
        double eng = 80;
        double science = 88;
        double odia = 90;
        double hindi = 95;

        double total = math + eng + science + odia + hindi;
        double average = total / 5;
        double percentage = (total/500) * 100;

        System.out.println(total);
        System.out.println(average);
        System.out.println(percentage);
    }
}