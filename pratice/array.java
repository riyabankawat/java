import java.util.Scanner;

public class array{
    public static void main(String[] args) {
        
    
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    System.out.println(Countofdidgit(n));


}
public static int Countofdidgit(int n ){
    
        int count = 0 ;
        while (n>0) {
           count++;
           n = n / 10;
        }
        return count ; 

    }

    public static boolean Armstrong_num(int n){
        int d = Countofdidgit(n);
        int sum = 0;
        while(n >0){
            int rem = n % 10;
            sum = (int) (sum + Math.pow(rem, d)); //typecasting
            n = n / 10;
        }
        if(sum == n){
            return true;
        }
        else{
            return false;
        }

    }
}

// armstrong number
