import java.util.Scanner;
public class practise3 {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        do
        {
            System.out.print("Enter the number:");
              int n=sc.nextInt();
              if(n%10==0)
              {
                break;
              }
        }while(true);
        sc.close(); 
    }
}
