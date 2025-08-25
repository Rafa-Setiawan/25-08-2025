import java.util.Scanner;

public class KantinMoklet{

static Scanner input = new Scanner (System.in);

    public static void main(String[] args) {
        System.out.println("LIST MAKANAN DI KANTIN PAK DIMAS");
        System.out.println("1.ES TEH JUMBO TER JUMBO");
        System.out.println("DENGAN HARGA 2000");
        System.out.println("2.Nasi Padang");
        System.out.println("DENGAN HARGA 20000");
        System.out.println("3.Es teler Pak dimas pasti bikin teler");
        System.out.println("DENGAN HARGA 10000");
        System.out.println("4.Nasi Goreng di goreng pake arang");
        System.out.println("DENGAN HARGA 16000");
        System.out.println("5.Ayam Geprek spesial");
        System.out.println("DENGAN HARGA 50000");
        System.out.println("======================================");

        System.out.println("Masukkan pilihan mkanan yang diinginkan");
        int pilihan = input.nextInt();
        System.out.println("Masukkan jumlah mkanan yang di inginkan");
        double jumlahMakanan = input.nextDouble();
        System.out.println("Masukkan jumlah uang yang dibawa");
        double uangDibawa = input.nextDouble();

        int totalbayar = 0;

        double EsTehJumboTerjumbo = 2000.0;
        double NasiPadang = 20000.0;
        double EsTeler = 10000.0;
        double NasiGoreng = 16000.0;
        double AyamGeprek = 50000.0;


        

  
   switch (pilihan){ 
    case 1:
    totalbayar = (int) (jumlahMakanan * EsTehJumboTerjumbo);
    break;
    case 2:
    totalbayar = (int) (jumlahMakanan * NasiPadang);
    break;
    case 3:
    totalbayar = (int) (jumlahMakanan * EsTeler);
    break;
    case 4:
    totalbayar = (int) (jumlahMakanan * NasiGoreng);
    break;
    case 5:
    totalbayar = (int) (jumlahMakanan * AyamGeprek);
 break;
   }
   System.out.println("Total Bayar: " + totalbayar);
   
   if(totalbayar>=50000){
    System.out.println("Anda mendapatkan diskon 5%");
    double diskon = totalbayar * 0.5;
    totalbayar = (int) (totalbayar - diskon);
    System.out.println("Total bayar diskon : " + diskon);
    System.out.println("Total bayar setelah diskon: " + totalbayar);
    System.out.println("uang yangn Di bawa: " + uangDibawa);
    System.out.println("uangkembalian:" + ("uangDibawa - totalbayar"));

   } else {
    System.out.println("Anda Tidak Mendapat diskon");
    System.out.println("Total bayar:" + totalbayar);
    System.out.println("uang yang di baw:" + uangDibawa);
    System.out.println("uang kembalian:" + (uangDibawa - totalbayar));
   }

  

  }

    }
    
