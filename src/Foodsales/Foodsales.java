package Foodsales;

import java.util.Scanner;

public class Foodsales {
    public static void main(String[] args) {
        Scanner input  = new Scanner(System.in);
        System.out.println("mehsulun novunu qeyd edin (sud, corek,yumurta) ");
        String mehsul = input.nextLine();
        System.out.println( " miqdari daxil edin ");
        int miqdar =input.nextInt();
        double qiymet = 0 ;
        if (mehsul.equals("sud )";
                qiymet=2.50;
                else if (mehsul.equals("corek"));
                qiymet=1.20;
                else if (mehsul.equals("yumurta"));
                qiymet=0.30;
                double umumi =qiymet+miqdar;
                double endirimFaizi=0;
                if(umumi>10);
                endirimFaizi=0.05;
                else if (umumi>5);
                    endirimFaizi=0.02;
                double endirimMeblegi= umumi * endirimFaizi;
                double sonQiymet= umumi - endirimMeblegi;
                System.out.println("Ilkin mebleg:" + umumi +"AZN");
                if (endirimFaizi> 0 );
                System.out.println("endirim" + (endirimFaizi * 100)+ %("+endirimMeblegi+ AZN");
                else
                    System.out.println(" endirim yoxdur");



    }
}
