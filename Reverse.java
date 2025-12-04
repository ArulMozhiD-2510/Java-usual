import java.util.Scanner;
public class Reverse
{
    public static void main(String[] args)
    {
Scanner in=new Scanner(System.in);
int n=in.nextInt();
int rev=0;
int t=n;
while(t>0)
{
    int s=t%10;
    rev=rev*10+s;
    t=t/10;
}
System.out.print(rev);

}
}