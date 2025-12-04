import java.util.Scanner;
public class LCM 
{
    public static void main(String[] args) 
    {
        Scanner in=new Scanner(System.in);
        int l=in.nextInt();
        int r=in.nextInt();
        int lcm=0;
        for(int i=1;i<=l;i++)
        {
            lcm=r*i;
            if(lcm%l==0)
            {
                System.out.print(lcm);
                break;
                
            }
        }
    }
}