import java.util.Scanner;
public class Table9multipilication 
{
    public static void main(String[] args) 
    {
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        if(n==0)
        {
            System.out.print("NULL");
        }
        for(int i=1;i<=n;i++)
        {
            if(i<n)
            {
                System.out.print(9*i+" ");
                
            }
            else
            {
                System.out.print(9*i);
            }
        }
    }
}