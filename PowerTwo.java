import java.util.Scanner;

public class PowerTwo{
    public static boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter an integer value for n: ");
        int n = scanner.nextInt();
        
        boolean result = isPowerOfTwo(n);
        System.out.println(result);
        
        scanner.close();
    }
}
