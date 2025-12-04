import java.util.Scanner;
public class ProductDigit 
{
    public static void main(String[] args) 
    {
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        int t=n,PD=1;
        while(t>0)
        {
            int DP=t%10;
            PD=PD*DP;
            t=t/10;
        }
        System.out.print(PD);
    }
    
}