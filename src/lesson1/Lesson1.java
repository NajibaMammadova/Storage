

import java.util.Scanner;

public class Lesson1 {

public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);
    System.out.println("Zehmet olmasa birinci dondurmanin qiymetini yazin:");
    double IceCream1 = sc.nextDouble();
    System.out.println("zehmet olmasa ikinci dondurmanin qiyetini yazin:");
    double IceCream2 = sc.nextDouble();
    double result = IceCream1 + IceCream2;
    System.out.println(result);

}
}