import java.util.Scanner;
public class practise2 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n;
        do {
            System.out.print("Enter the number: ");
            n = sc.nextInt();
            if (n == 0) {
                break;
            }
            if (n % 10 == 0) {
                continue;
            }
            System.out.println(n + " ");
        } while (true);
        sc.close();
    }
}
