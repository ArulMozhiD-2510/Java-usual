import java.util.Scanner;
public class Check_prime 
{
    public static void main(String[] args)
    { 
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        boolean Prime=true;
        if(n<=1)
        {
            Prime=false;
        }
        else
        {
        for(int i=2;i<=n/2;i++)
        {
            
            if(n%i==0)
            {
                Prime=false;
            }
        }
        }
        if(Prime)
        {
            System.out.print("yes");
        }
        else
        {
        System.out.print("no");
        
        }
        
    }
}