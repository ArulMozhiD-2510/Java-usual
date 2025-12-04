import java.util.Scanner;
public class next_power_Of2 
{
    public static void main(String[] args) 
    { 
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        int P=1;
        while(P<=n)
        {
            P=P*2;
        }
        System.out.print(P);
    }
}