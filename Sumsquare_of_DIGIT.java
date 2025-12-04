import java.util.Scanner;
public class Sumsquare_of_DIGIT 
{
    public static void main(String[] args) 
    {
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        int s=0;
        while(n>0)
        {
            int DP=n%10;
            s=s+(DP*DP);
            n=n/10;
        }
        System.out.print(s);
    }
}