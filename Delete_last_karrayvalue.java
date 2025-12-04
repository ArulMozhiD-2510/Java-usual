import java.util.Scanner;
public class Delete_last_karrayvalue 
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
        for(int i=0;i<n-k;i++)
        {
            if(i<(n-k)-1)
            
            {
            System.out.print(ar[i]+" ");
            }
            else
            {
                System.out.print(ar[i]);
            }
        }
    }
}