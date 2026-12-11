import java.util.Scanner;
public class squarepattern {
    public static void main(String args[])
    {
        //To print pattern using for loop
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number:");
        int n=sc.nextInt();
        for(int i=1;i<=n;i++)
        {
            System.out.println("* * * * *");
        }
        sc.close();
    }
}
