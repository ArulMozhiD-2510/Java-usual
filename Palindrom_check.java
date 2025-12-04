import java.util.Scanner;
public class Palindrom_check
{
    public static void main(String[] args)
    { 
        Scanner in=new Scanner(System.in);
        String w=in.next();
        String m=new StringBuilder(w).reverse().toString();
        if(w.equals(m))
        {
            System.out.print("yes");
        }
        else
        {
            System.out.print("no");
        }
        
    }
}