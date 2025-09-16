package Task2;

import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("qehremanlar ");
        int q=input.nextInt();

        switch (q) {

            case 1:
                System.out.println("batman");
break;
            case 2:

                System.out.println("superman ");
                break;
            case 3:
                System.out.println("ironman");
                break;

            default:
                System.out.println("invalid name ");



        }
    }
}
