import java.util.Scanner;
public class Odd_digit
{
    public static void main(String[] args) 
    {
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        int r=0,c=0,b=0;
        while(n>0)
        {
            int D=n%10;
            r=r*10+D;
            n=n/10;
            b++;
        }
        int t=r;
        
        int o=0;
        while(r>0)
        {
            int OD=r%10;
            if(OD%2!=0)
            {
                o++;
            }
            r=r/10;
        }
        while(t>0)
        {
            int s=t%10;
            
            if(s%2!=0)
            
            {
                c++;
                if(c<o)
                {
                System.out.print(s+" " );
                
                }
                 else
                 {
                     System.out.print(s);
                 }
            }
            t=t/10;
        }
        if(c==0)
        {
            System.out.println("-1");
        }
    }
}