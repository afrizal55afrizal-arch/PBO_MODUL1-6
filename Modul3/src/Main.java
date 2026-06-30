import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        boolean berjalan = true;
        while (berjalan){
            System.out.println("\n========== MENU BUILDING ==========");
            System.out.println("1. Tambah Cinema");
            System.out.println("2. Tambah Apartment");
            System.out.println("3. Tambah Hospital");
            System.out.println("4. View All Building");
            System.out.println("5. Exit");
            System.out.print("Pilih menu (1-5) : ");
            int pilih = input.nextInt();
            input.nextLine();

            switch (pilih){
                case 1:
                    System.out.print("\nMasukkan nama gedung: ");
                    String aname = input.nextLine();
                    System.out.print("\nMasukkan Alamat gedung: ");
                    String aalamat = input.nextLine();
                    System.out.print("\nMasukkan Jumlah lantai: ");
                    int ajumlahlantai = input.nextInt();
                    input.nextLine();
                    Apartemen apartemen = new Apartemen(aname,aalamat,ajumlahlantai);
               break;
                case 2:
                    System.out.print("\nMasukkan nama gedung: ");
                    String cname = input.nextLine();
                    System.out.print("\nMasukkan Alamat gedung: ");
                    String calamat = input.nextLine();
                    System.out.print("\nMasukkan Jumlah lantai: ");
                    int cjumlahlantai = input.nextInt();
                    Cinema cinema = new Cinema(cname,calamat,cjumlahlantai);
                break;
                case 3:
                    System.out.print("\nMasukkan nama gedung: ");
                    String hname = input.nextLine();
                    System.out.println("\nMasukkan Alamat gedung: ");
                    String halamat = input.nextLine();
                    System.out.print("\nMasukkan Jumlah lantai: ");
                    int hjumlahlantai = input.nextInt();
                    System.out.print("\nMasukkan Jumlah kamr: ");
                    int hjumlahkamar = input.nextInt();

                    Hospital rumahsakit = new Hospital(hname,halamat,hjumlahlantai,hjumlahkamar);
                    break;
                case 4: berjalan = false;
                    System.out.println("Terimakasi");
                default:
                    System.out.println("inputan yang anda masukkan salah");
            }
        }input.close();
    }
}