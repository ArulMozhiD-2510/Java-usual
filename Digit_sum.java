import java.util.Scanner;
public class Digit_sum 
{
    public static void main(String[] args) 
    {
        Scanner in=new Scanner(System.in);
        long n=in.nextLong();
        long s=0;
        while(n>0)
        {
            long i=n%10;
            s=s+i;
            n=n/10;
        }
        System.out.print(s);
    }
    
}