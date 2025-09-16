import java.util.Scanner;

public class Shopping {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("kitabin qiymetini daxil edin");
        int kitabQiymeti = sc.nextInt();
        System.out.println("deterin qiymetini daxil edin");
        int defterQiymeti=sc.nextInt();
        int umumiMebleg=kitabQiymeti+defterQiymeti;
        System.out.println(umumiMebleg + " AZN");
                if (umumiMebleg>50);
                System.out.println("50 AZN dan cox alis verise gore pulsuz catdirilma");

    }
}
