import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        boolean berjalan = true;

        while (berjalan){
            System.out.println("========================");
            System.out.println("SELAMAT DATANG SMART UMM");
            System.out.println("1.Add New Gedung");
            System.out.println("2.View All Gedung");
            System.out.println("3.Exit");
            System.out.println("========================");
            System.out.print("Pilih 1-3 ");

            int pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan){
                case 1:
                    System.out.print("Masukkan Nama Gedung: ");
                    String name = input.nextLine();

                    System.out.print("Masukkan Alamat: ");
                    String alamat = input.nextLine();

                    System.out.print("Jumlah Lantai: ");
                    int lantai = input.nextInt();

                    input.nextLine();

                    System.out.println("=====RECORD=====");
                    System.out.println("Nama Gedung "+name);
                    System.out.println("Alamat "+alamat);
                    System.out.println("Jumlah Lantai "+lantai);
                    System.out.println("==================");

                    break;

                case 2:
                    System.out.println("Fitur masih belum ada");
                    break;

                case 3:
                    berjalan = false;
            }

        }input.close();
    }

}