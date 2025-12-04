import java.util.Scanner;
public class number_range 
{
    public static void main(String[] args) 
    {
        Scanner in=new Scanner (System.in);
        int n=in.nextInt();
        int l=in.nextInt();
        int r=in.nextInt();
        if(n>l&&n<r)
        {
            System.out.print("yes");
        }
        else
        {
            System.out.print("no");
            
        }
    }
}