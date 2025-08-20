import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;
import java util.*;

public class Maxcount {
   private ArrayList<Integer> arr = new ArrayList();

   public Maxcount() {
      Scanner var1 = new Scanner(System.in);
      System.out.println("Enter the number of elements in the array:");
      int var2 = var1.nextInt();

      if (var2 <= 0) {
         System.out.println("No elements to input.");
         return;
      }

      System.out.println("Enter the elements:");
      for(int var3 = 0; var3 < var2; ++var3) {
         this.arr.add(var1.nextInt());
      }

      // Do not close System.in scanner
      // var1.close();
   }

   public int maxCount() {
      if (this.arr.isEmpty()) {
         System.out.println("Array is empty. No maximum value.");
         return 0;
      } else {
         int var1 = this.arr.get(0);
         Iterator var2 = this.arr.iterator();

         while(var2.hasNext()) {
            int var3 = (Integer)var2.next();
            if (var3 > var1) {
               var1 = var3;
            }
         }

         return var1;
      }
   }

   public static void main(String[] var0) {
      Maxcount var1 = new Maxcount();
      if (!var1.arr.isEmpty()) {
         System.out.println("Maximum value of the array: " + var1.maxCount());
      }
   }
}