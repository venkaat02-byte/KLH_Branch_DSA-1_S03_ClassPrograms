import java.util.Scanner;

class Power {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter exponent: ");
        int n = sc.nextInt();

        int power = 1;
             c   
        for (int i = 1; i <= n; i++) {
            power = power * 3;
        }

        System.out.println("Power of 3 = " + power);
    }
}