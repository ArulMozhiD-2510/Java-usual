import java.util.Scanner;
public class Oddeven_Diffr
{
    public static void main(String[] args) 
    {
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        int m=in.nextInt();
        int o=n-m;
        if(o%2==0)
        {
            System.out.print("even");
        }
        else
        {
            System.out.print("odd");
            
        }
    }
}