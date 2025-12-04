import java.util.Scanner;
public class Sum_negative 
{
    public static void main(String[] args) 
    {
        Scanner in=new Scanner(System.in);
        int mb=in.nextInt();
        int[]ar=new int[mb];
        for(int i=0;i<mb;i++)
        {
            ar[i]=in.nextInt();
        }
        int s=0;
        for(int i=0;i<mb;i++)
        {
            if(ar[i]<0)
            
            {
                s=s+ar[i];
            }
        }
            System.out.print(s);
    }
}