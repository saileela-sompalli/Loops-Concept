import java.util.Scanner;
public class practise5 {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int evensum=0;
        int oddsum=0;
        do
        {
            System.out.print("Enter the number:");
            int n=sc.nextInt();
            if(n==0)
            {
                break;
            }
            if(n%2==0)
            {
                evensum=evensum+n;
            }
            else
            {
                oddsum=oddsum+n;
            }
        }while(true);
        System.out.println("Evensum:"+evensum);
        System.out.println("Oddsum:"+oddsum);
        sc.close();
        }

    }
