import java.util.Scanner;
public class Three_multiples 
{
    public static void main(String[] args) 
    {
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        for(int i=1;i<=3;i++)
        {
            if(i<3)
            {
                System.out.print(n*i+" ");
            }
            else
            {
                System.out.print(n*i);
                
            }
        }
    }
}