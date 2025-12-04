import java.util.Scanner;
public class numberexist 
{
    public static void main(String[] args) 
    {
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        int k=in.nextInt();
        int[] ar=new int[n];
        for(int i=0;i<n;i++)
        {
            ar[i]=in.nextInt();
        }
        boolean f=false;
        for(int i=0;i<n;i++)
        {
            
            if(ar[i]==k)
            {
                f=true;
            }
        }
        if(f)
        {
            System.out.print("yes");
        }
        else
        {
            System.out.print("no");
        }
        
    }
    
}