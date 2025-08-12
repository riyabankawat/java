package pratice;

public class Armstrong {
    public static void main(String[] args) {
        int number = 153; // Example number
        if (isArmstrong(number)) {
            System.out.println(number + " is an Armstrong number.");
        } else {
            System.out.println(number + " is not an Armstrong number.");
        }
}

public static boolean isArmstrong(int n){
    int temp = n ;
    int count = 0;
    int sum = 0;

    while(temp != 0){
        count++;
        temp /= 10;
    }

    temp = n;
    while(temp != 0){
        int digit = temp % 10;
        sum += (int)Math.pow(digit , count);
        temp /= 10;
    }
    return sum == n;
}
}

