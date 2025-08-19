import java.util.ArrayList;
import java.util.Scanner;

public class Maxcount {
    private ArrayList<Integer> arr;

    public Maxcount() {
        arr = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements in the array:");
        int n = sc.nextInt();
        System.out.println("Enter the elements:");
        for (int i = 0; i < n; i++) {
            arr.add(sc.nextInt()); 
        }
        sc.close();
    }

    public int maxCount() {
        if (arr.isEmpty()) return 0;
        int max = arr.get(0);
        for (int num : arr) {
            if (num > max) {
                max = num;
            }
        }
        return max;
    }

    public static void main(String[] args) {
        Maxcount mc = new Maxcount();
        System.out.println("Maximum value: " + mc.maxCount());
    }
}