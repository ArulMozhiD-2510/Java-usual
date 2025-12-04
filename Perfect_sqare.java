import java.util.Scanner;
public class Perfect_sqare 
{
    public static void main(String[] args) 
    {
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        int m=in.nextInt();
        int z=n*m;
        int sr=(int)Math.sqrt(z);
        if(sr*sr==z)
        {
            System.out.print("yes");
        }
        else
        {
            
            System.out.print("no");
        }
    }
}