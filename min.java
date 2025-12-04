import java.util.Scanner;
public class min 
{
    public static void main(String[] args) 
    { 
        Scanner in=new Scanner(System.in);
        int[] arr=new int[10];
        for(int i=0;i<10;i++)
        {
            arr[i]=in.nextInt();
        }
    int m=arr[0];
    for(int i=1;i<10;i++)
        {
            if(arr[i]< m)
            {
                
                 m=arr[i];
            }
        }
        System.out.print(m);
    }
}