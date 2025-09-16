package cosmicjuice;

import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(" portagal siresinin miqdarini daxil edin (ml):");
        int banan = sc.nextInt();
        System.out.println(" alma siresinin miqdarini daxil edin (ml):");
        int alma = sc.nextInt();
        int total = banan + alma;
        int tamStakan = total / 250 ;
        System.out.println("total miqdar : + total + ml " + total);
        System.out.println("tam stekan sayi " + tamStakan);
        System.out.println("artiq qalan + qaliq + ml");

    }
}
