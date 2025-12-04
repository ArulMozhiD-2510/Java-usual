import java.util.Scanner;
public class leepyear_check 
{
    public static void main(String[] args) 
    {
        Scanner in=new Scanner(System.in);
        int y=in.nextInt();
        if(y%4==0)
        {
            System.out.print("Y");
        }
        else
        {
            System.out.print("N");
        }
    }
    
}