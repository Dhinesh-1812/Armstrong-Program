//Write a program list of armstrong number in term of Highest value
import java.util.Scanner;

public class Highest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the lower and upper limit");
        int l = sc.nextInt();
        int u = sc.nextInt();
        for(int i = u; i>=l; i--) {
            int n = i;
            int temp = n;
            int sum = 0;
            int count = 0;
            while (n > 0) {
                n /= 10;
                count++;
            }
            n = temp;
            while (n > 0) {
                int r = n % 10;
                sum += (int) Math.pow(r, count);
                n /= 10;
            }
            if (sum == temp) {
                System.out.println(sum+" is Highest Armstrong");
                return;
            }
        }
    }
}