import java.util.Scanner;
public class Count_number 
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
        int c=0;
        for(int i=0;i<n;i++)
        {
            
            if(k==ar[i])
            {
                c++;
            }
        }
        if(c==0)
        {
            System.out.print("-1");
        }
        else
        {
            System.out.print(c);
        }
        
    }
    
}