import java.util.Scanner;

public class ShoppingCart {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int product1, product2, product3;
        System.out.println("birinci mehsulun qiymetini daxil edin");
        product1 = sc.nextInt(); // Scanner yox sc yazilacaq
        System.out.println("ikinci mehsulun qiymetini daxil edin");
        product2 = Scanner.nextInt();
        System.out.println("ucuncu mehsulun qiymetini daxil edin");
        product3 = Scanner.nextInt();
        int total = product1 + product2 + product3;
        double avarage = total / 3.0;
        int product = product1 * product2 * product3;
        System.out.println("results");
        System.out.println("butun mehsullarin cemi" + total);
        System.out.println("butun mehsullarin hasili" + product);

    }
}

