import java.util.Scanner;
public class Smallest 
{
    public static void main(String[] args) 
    {
        Scanner in=new Scanner(System.in);
        int n1=in.nextInt();
        int n2=in.nextInt();
        if(n1<n2)
        {
            System.out.print(n1);
        }
        else
        {
            System.out.print(n2);
        }
        
    }
}