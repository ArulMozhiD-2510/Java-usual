import java.util.Scanner;
public class GCD 
{
    public static void main(String[] args) 
    {
        Scanner in=new Scanner(System.in);
        int n1=in.nextInt();
        int n2=in.nextInt();
        if(n1==0||n2==0)
        {
            System.out.print("-1");
            return;
        }
        while(n2!=0)
        {
            int t=n2;
            
            n2=n1%n2;
            n1=t;
        }
        System.out.print(n1);
    }
}