import java.util.Scanner;
public class Armstrong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the values");
        int n = sc.nextInt();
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
        if (sum == temp) System.out.println("Armstrong");
        else System.out.println("Not an Armstrong");
    }
}