import java.util.Scanner;
public class practise {
    public static void main(String args[])
    {
        //To print the numbers from 1 to n using while loop
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number:");
        int n=sc.nextInt();
        int i=1;
        while(i<=n)
        {
            System.out.print(i+" ");
            i++;
        }
        sc.close();
    }
}
