import java.util.Scanner;
public class nth_term_Square 
{
    public static void main(String[] args) 
    {
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        if(n<0)
        {
            System.out.print("Error");
        }
        else if(n>0)
        {
            System.out.print(n*n);
        }
        else
        
        {
            System.out.print("0");
        }
    }
}