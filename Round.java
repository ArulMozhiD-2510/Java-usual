import java.util.Scanner;
public class Round 
{
    public static void main(String[] args) 
    {
        Scanner in=new Scanner(System.in);
        double n=in.nextDouble();
        int r=(int)Math.ceil(n);
        System.out.print(r);
    }
}