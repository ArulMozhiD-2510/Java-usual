import java.util.Scanner;
public class max_consecutivepair
{
    public static void main(String[] args) 
    {
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        int[] ar=new int[n];
        for(int i=0;i<n;i++)
        {
            ar[i]=in.nextInt();
        }
        for(int i=0;i<n-1;i++)
        {
            if(i<n-2)
            {
                
            if(ar[i]<ar[i+1]||ar[i]==ar[i+1])
            {
                ar[i]=ar[i+1];
                int mx=ar[i];
                System.out.print(mx+" ");
            }
            else
            {
                System.out.print(ar[i]+" ");
            }
            }
            else 
            {
                
                if(ar[i]<ar[i+1]||ar[i]==ar[i+1])
                
                {
                    ar[i]=ar[i+1];
                    int mx=ar[i];
                    System.out.print(mx);
                }
                
                else 
                {
                    System.out.print(ar[i]);
                }
            }
        }
    }
}