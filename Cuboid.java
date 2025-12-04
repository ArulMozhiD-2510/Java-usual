import java.util.Scanner;
public class Cuboid 
{
    public static void main(String[] args) 
    {
Scanner in=new Scanner(System.in);
int l=in.nextInt();
int b=in.nextInt();
int h=in.nextInt();
System.out.print(2*((l*b)+(b*h)+(h*l))+" ");
System.out.print(l*b*h);
    }
}