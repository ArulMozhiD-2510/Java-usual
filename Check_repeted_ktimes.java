import java.util.Scanner;
public class Check_repeted_ktimes 
{
    public static void main(String[] args) 
    {
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        int k=in.nextInt();
        int[]ar=new int[n];
        for(int i=0;i<n;i++)
        {
            ar[i]=in.nextInt();
        }
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n-i-1;j++)
            
            {
                if(ar[j]>ar[j+1])
                {
                    int temp=ar[j];
                    ar[j]=ar[j+1];
                    ar[j+1]=temp;
                }
            }
        }
        int count=1,f=0,fg=1;
        for(int i=1;i<n;i++)
        {
            if(ar[i]==ar[i-1])
            
            {
                
                count++;
            }
            else  
            {
                if(count==k)
                
                {
                    if(f!=0)
                    {
                    System.out.print(" ");
                    }
                    System.out.print(ar[i-1]);
                    f=1;
                }
                count=1;
            }}
            if(count==k)
            {
                if(f!=0)
                {
                    System.out.print(" ");
                }
                System.out.print(ar[n-1]);
                f=1;
            }
            if(f!=1)
            
            
            
            {
                System.out.print("-1");
            }
    }
}