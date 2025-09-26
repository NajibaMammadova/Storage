package studentManagementSystem;

import java.util.Scanner;

public class StudentManagementSystem {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print(" Nece sagird elave etmek isteyirsiniz  : ");
        int n = input.nextInt();
        // Telebe melumatlari ucun arraylar
        String[] adlar = new String[n];
        int[] yash = new int[n];
        double [] ortalama = new double[n];
        char [] sinif = new char[n];
        boolean[] passeed= new boolean[n];
        // Telebe qeydiyyati
        for (int i=0;i<n;i++)
        {
            System.out.println("\n telebe" +(i +1) + " :" );
            System.out.println(" Ad: ");
            adlar[i] = input.next();
            System.out.print(" Yash ");
            yash[i] = input.nextInt();
            System.out.print(" ortalama: ");
            ortalama[i] = input.nextDouble();
            if(ortalama[i]>= 90 ) ortalama [i] = 'A';
            else if (ortalama[i] >= 80 ) ortalama [i] = 'B';
            else if (ortalama[i] >= 70 ) ortalama [i] = 'C';
            else if (ortalama[i] >= 60 ) ortalama [i] = 'D';
            else ortalama [i] = 'F';
            passeed[i] = ortalama[i] >= 60;
            //Menyu
            do {System.out.println("\n Menyu :");
                System.out.println(" 1. Butun sagirdleri goster  ");
                System.out.print(" 2. Ortalamani goster ");
                System.out.print(" 3. Sagirdi axtar (ada gore) ");
                System.out.print(" 4. Yash araligini gore secin ");
                System.out.print(" 5. Kecid statusunu goster ");
                System.out.print(" 6. Ortalamaya gore siralama ");
                System.out.print(" 7. Secim edin : ");
                int choice = input.nextInt();
            } switch (choice) {
                case 1 :
                    System.out.print(" \n Butun telebler :  ");
                    for (int i =0 ; i < n ;i++ )
                        System.out.print(adlar[i] + " yash :" + yash[i] +"ortalama" + ortalama[i] );
                    break;
                    case 2 :
                        double sum =0;
                                int minIndex=0,maxIndex=0,passpoint=0,failcount=0,agesum=0;
                                for ( int i=0; i < n ;i++ )
                                    sum += ortalama[i];
                                agesum+= yash[i];
                                if ( ortalama [i] > ortalama[minIndex] )minIndex = i;
                                if (ortalama [i] < ortalama[maxIndex] )maxIndex = i;
                                if (passeed[i]) passeed++ ;
                                else failcount++;
                                System.out.println(" \n statistikalar:); "
                                        System.out.println("En yuksek ortalama " + adlar[maxIndex]+ ortalama[maxIndex] );
                               System.out.println("En asagi ortalam " + adlar[minIndex]+ ortalama[minIndex] );
            }System.out.println("Kecen:" + passeed+ "nefer");
            System.out.println("qalan:" + failcount + "nefer");
            break;
            case 3
                System.out.println("sagirdin adini yazin:");
            String adlar = boolean ad false;
            for ( int i =0 i <n ;i++ )
            {
                if (adlar[i].equalsIgnoreCase(adlar));
                System.out.println(adlar[i]+ "yash "+ yash[] + ortalama[] "qiymet" ,"kecid :" (passeed[i]?"kecdi": "qaldi"));
                adlar= true;
                if ( !adlar );
                System.out.println("sagird tapilmadi");
                break;
                System.out.println("Proqram bitdi ");



            }


        )
        }
        }



    }