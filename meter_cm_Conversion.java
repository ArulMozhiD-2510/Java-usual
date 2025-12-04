import java.util.Scanner;
public class meter_cm_Conversion
{
    public static void main(String[] args) 
    {
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        System.out.println(n*1000);
        System.out.print(n*100000);
    }
}