import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        Apartemen apartemen = null;
        Cinema cinema = null;
        Hospital rumahsakit = null;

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
                    System.out.print("Masukkan nama gedung: ");
                    String aname = input.nextLine();
                    System.out.print("Masukkan Alamat gedung: ");
                    String aalamat = input.nextLine();
                    System.out.print("Masukkan Jumlah lantai: ");
                    int ajumlahlantai = input.nextInt();
                    System.out.print("pendapatan bulan ini: ");
                    double arevenue = input.nextDouble();
                    input.nextLine();
                    System.out.print("Status bangunan: ");
                    Status astatus = Status.valueOf(input.nextLine());

                    apartemen = new Apartemen(aname,aalamat,ajumlahlantai,arevenue,astatus);

                    break;
                case 2:
                    System.out.print("\nMasukkan nama gedung: ");
                    String cname = input.nextLine();
                    System.out.print("\nMasukkan Alamat gedung: ");
                    String calamat = input.nextLine();
                    System.out.print("\nMasukkan Jumlah lantai: ");
                    int cjumlahlantai = input.nextInt();
                    System.out.print("pendapatan bulan ini: ");
                    double crevenue = input.nextDouble();
                    System.out.print("Status bangunan: ");
                    input.nextLine();
                    Status cstatus = Status.valueOf(input.nextLine());
                    cinema = new Cinema(cname,calamat,cjumlahlantai,crevenue,cstatus);
                    break;
                case 3:
                    System.out.print("\nMasukkan nama gedung: ");
                    String hname = input.nextLine();
                    System.out.print("\nMasukkan Alamat gedung: ");
                    String halamat = input.nextLine();
                    System.out.print("\nMasukkan Jumlah lantai: ");
                    int hjumlahlantai = input.nextInt();
                    System.out.print("\nMasukkan Jumlah kamr: ");
                    int hjumlahkamar = input.nextInt();
                    input.nextLine();
                    System.out.print("Status bangunan: ");
                    Status hstatus = Status.valueOf(input.nextLine());

                    rumahsakit = new Hospital(hname,halamat,hjumlahlantai,hjumlahkamar);
                    break;
                case 4:
                    //tampilkan gedung
                    if (apartemen != null) {
                        apartemen.Tampilkangedung();
                    }else {
                        System.out.println("tidak ada bangunan Apartemen");
                    }

                    if (cinema != null) {
                        cinema.Tampilkangedung();
                    }else{
                        System.out.println("tidak ada bangunan cinema");
                    }

                    if (rumahsakit != null) {
                        rumahsakit.Tampilkangedung();
                    }else {
                        System.out.println("tidak ada bangunan rumah sakit");
                    }
                    break;
                case 5: berjalan = false;
                    System.out.println("Terimakasi");
                default:
                    System.out.println("inputan yang anda masukkan salah");
            }
        }input.close();
    }
}