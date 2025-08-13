import java.util.*;
public class CalcEgg {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the amount of egg you have");
        int egg = sc.nextInt();
        int gross = egg/144;
        int leftfordozen = egg%144;
        int dozen = leftfordozen/12;
        int leftforlast = leftfordozen%12;
        System.out.println("your no. of egg is  "+gross +"  gross. "+  dozen+" dozen and "+leftforlast);
    }
    
}
