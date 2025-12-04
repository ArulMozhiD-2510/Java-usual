import java.util.Scanner;
public class farenheit_conversion 
{
    public static void main(String[] args)
    {
        Scanner in=new Scanner(System.in);
        int c=in.nextInt();
        double f= c*(9.00/5.00)+32;
        System.out.printf("%.2f",f);
}
}