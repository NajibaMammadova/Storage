package Socialmedia;

import java.util.Scanner;

public class Socialmedia {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("zehmet olmasa paylasimin metn uzunlugunu daxil edin");
        int textLenght =input.nextInt();
        System.out.println("sekil varmi?");
        boolean imagine =input.nextBoolean();
        System.out.println("paylasimin beyenilme sayini daxil edin");
        int likes = input.nextInt();
        if (textLenght >100 || likes > 500);
        System.out.println("populyar paylasimdir");
        else if (imagine|| textLenght>50);
        System.out.println(" maraqli paylasimdir");
        else
            System.out.println("standart paylasimdir");





    }
}
