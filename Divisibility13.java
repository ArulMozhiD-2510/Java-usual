import java.util.Scanner;
public class Divisibility13 
{
    public static void main(String[] args) 
    { 
        Scanner in=new Scanner(System.in);
        int n = in.nextInt();
        if(n%13==0)
        {
            System.out.print("yes" );
        }
        else
        {
            System.out.print("no" );
        }
    }
    
}