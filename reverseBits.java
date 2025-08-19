
import java.util.Scanner;

public class reverseBits {
    public int reverseBit(int n) {
        int result = 0;
        for (int i = 0; i < 32; i++) {
            result <<= 1;          
            result |= (n & 1);     
            n >>= 1;               
        }
        return result;
    }

    public static void main(String[] args) {
        reverseBits sol = new reverseBits();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer value for n: ");
        int n = sc.nextInt();       
        System.out.println(sol.reverseBit(n));
    }
}
