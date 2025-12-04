import java.util.Scanner;
public class factors 
{
    public static void main(String[] args) 
    {
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        for(int i=1;i<=n;i++)
        {
            if(n%i==0)
            {
                if(i<n)
                {
                System.out.print(i+" ");
                }
                else System.out.print(i);
                
            }
            
        }
    }
}