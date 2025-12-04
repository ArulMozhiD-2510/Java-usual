import java.util.Scanner;
public class Sorting_check 
{
    public static void main(String[] args)
    {
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        int k=in.nextInt();
        int ar[]=new int[n];
        for(int i=0;i<n;i++)
        {
            ar[i]=in.nextInt();
        }
        int f =0;
        for(int i=0;i<n;i++)
        {
            
            if(ar[i]==k)
            {
                f=1;
            }
        }
        if(f==1)
        {
            System.out.print("yes");
        }
        else
        {
            System.out.print("no");
        }
        
    }
    
}