import java.util.Scanner;
class Solution {
    public int hammingWeight(int n) {
        String Binary = Integer.toBinaryString(n);

        int count = 0;
        for (char c : Binary.toCharArray()){
            if (c == '1'){
            count++;
            }
        }

        return count;

        
    }
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    
    
    Solution sol = new Solution();
    System.out.println(sol.hammingWeight(n));
    sc.close();
    }
}