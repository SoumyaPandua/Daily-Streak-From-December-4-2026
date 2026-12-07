public class DaysIntoYearMonth{
    public static void main(String[] args){
        int days = 392;
        int year = days / 365;
        int month = (days - (365 * year)) / 30;
        int day = days - (365 * year) - (month * 30);
        System.out.println(year);
        System.out.println(month);
        System.out.println(day);
    }
}