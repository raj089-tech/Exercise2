import java.util.*;
public class Greeting {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your name here.  ");
        String name = sc.nextLine();
        System.out.println("hey "+name.toUpperCase()+" nice to meet you!");

    }
    
}
