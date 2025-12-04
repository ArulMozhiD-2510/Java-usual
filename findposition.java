import java.util.Scanner;
public class findposition 
{
    public static void main(String[] args) 
    {
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        int k=in.nextInt();
        int f=0;
        int[]ar=new int[n];
        for(int i=0;i<n;i++)
        {
            ar[i]=in.nextInt();
        }
        for(int i=0;i<n;i++)
        {
            
            if(ar[i]==k)
            {
                System.out.print(i+1);
                f=1;
            }
        }
        if(f==0)
        {
            System.out.print("-1");
        }
    }
}