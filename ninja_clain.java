import java.util.Scanner;
public class ninja_clain 
{
    public static void main(String[] args) 
    { 
        Scanner in=new Scanner(System.in);
        int kc=in.nextInt();
        int oc=in.nextInt();
        if(kc>oc)
        {
            System.out.print(kc-oc);
        }
        else
        {
            System.out.print(oc-kc);
        }
        
    }
}