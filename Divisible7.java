import java.util.Scanner;
public class Divisible7
{
    public static void main(String[] args)
    {
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        if(n%7==0)
        {
            System.out.print("yes");
        }
        else
        {
        System.out.print("no");    
        }
    }
    
}