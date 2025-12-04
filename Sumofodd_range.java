import java.util.Scanner;
public class Sumofodd_range 
{
    public static void main(String[] args) 
    {
        Scanner in=new Scanner(System.in);
        int l=in.nextInt();
        int r=in.nextInt();
        int s=0;
        for(int i=l;i<=r;i++)
        {
            if(i%2!=0)
            {
                s=s+i;
            }
        }
        
        System.out.print(s);
    }
}