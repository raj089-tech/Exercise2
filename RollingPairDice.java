public class RollingPairDice {
    public static void main(String[] args) {
        int dice1 = (int)(Math.random()*6)+1;
        int dice2 = (int)(Math.random()*6)+1;
        System.out.println("the first dice comes up with  "+dice1);
        System.out.println("the second dice comes up with  "+dice2);
        int total = dice1+dice2;
        System.out.println("your total roll is "+total);
       
       
    }

    
}
