import java.util.Scanner;
public class Difference_maxmin 
{
    public static void main(String[] args) 
    {
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        int[]ar=new int[n];
        for(int i=0;i<n;i++)
        {
            ar[i]=in.nextInt();
        }
        int mi=ar[0];
        int mx=ar[0];
        for(int i=1;i<n;i++)
        {
            
            if(mi>ar[i])
            {
                mi=ar[i];
            }
            if(mx<ar[i])
            {
                mx=ar[i];
            }
        }
        System.out.print(mx-mi);
    }
}