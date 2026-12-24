import java.util.Scanner;

public class LeastCommonMultiple {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number: ");
        int n1 = sc.nextInt();
        System.out.println("Enter second number: ");
        int n2 = sc.nextInt();
        int lcm = n1*n2;
        for(int i=Math.max(n1, n2); i<lcm; i++) {
            if(i%n1==0 && i%n2==0) {
                lcm = i;
                break;
            }
        }
        System.out.println("Least Common Multiple is "+lcm);
        sc.close();
    }
}
