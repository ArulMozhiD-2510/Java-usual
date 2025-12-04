import java.util.Scanner;
public class Divisibility_check
{
    public static void main(String[] args)
    {
        Scanner in=new Scanner(System.in);
        int q=in.nextInt();
        int f=0;
        for(int i=2;i<=q/2;i++)
        {
            if(q%i==0)
            {
                f=1;
            }
        }
        if(f==1)
        
        {
            System.out.print("yes");
        }
        else
        {
            System.out.print("no");
        }
    }
}