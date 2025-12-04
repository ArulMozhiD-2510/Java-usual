import java.util.Scanner;
public class Daysin_month 
{
    public static void main(String[] args) 
    {
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        if(n==1||n==3||n==5||n==7||n==8||n==10||n==12)
        {
            System.out.print("31");
        }
        else if(n==2)
        {
            System.out.print("28");
        }
        else if(n==4||n==6||n==9||n==11)
        
        {
            System.out.print("30");
        }
        else
        {
            System.out.print("Error");
        }
    }
}