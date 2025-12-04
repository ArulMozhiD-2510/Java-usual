import java.util.Scanner;
public class String_length_withoutfunc
{
    public static void main(String[] args) 
    {
        Scanner in=new Scanner(System.in);
        String q = in.nextLine();
        int c=0;
        for(char x:q.toCharArray())
        {
            c++;
        }
        System.out.print(c);
    }
}