package pratice;
public class Hcf {
     public static void main(String[] args) {
         
         int a = 4;
         int b = 6;
         System.out.println("The GCD of " + a + " and " + b + " is: " + GCD(a, b));
     }
    public static int GCD(int a, int b) {
         while( b != 0){
          int temp = b;
            b = a % b;
            a = temp;
         }
         return a;
    }
}

