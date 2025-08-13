import java.util.*;
public class CalcDollar {
    public static void main(String[] args) {
        double quarter = 0.25;
        double dimes = 0.10;
        double nickels = 0.05;
        double pennis = 0.01;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter how many quarters do you have");
        double quar = sc.nextDouble();
        System.out.println("how many dimes you have");
        double dim = sc.nextDouble();
        System.out.println("how many nickels do you have");
        double nic = sc.nextDouble();
        System.out.println("enter how many pennis do you have");
        double penn = sc.nextDouble();
        double total = (quar*quarter)+(dim*dimes)+(nic*nickels)+(penn*pennis);
        System.out.printf("%1.2f", total);
        

    }
}
