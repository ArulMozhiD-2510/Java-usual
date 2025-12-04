import java.util.Scanner;
public class Print5_times 
{
    public static void main(String[] args) 
    {
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        for(int i=0;i<5;i++)
        {
            System.out.println(n);
        }
    }
}