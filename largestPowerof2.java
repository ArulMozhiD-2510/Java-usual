import java.util.Scanner;
public class largestPowerof2 
{
    public static void main(String[] args) 
    {
        Scanner in=new Scanner(System.in);
        int number=in.nextInt();
        int f=1;
        while(number%2==0)
        {
                 number/=2;
                 f*=2;
        }
        System.out.print(f);
    }
}