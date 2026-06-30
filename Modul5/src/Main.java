import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static Status inputStatus(Scanner input) {

        while (true) {

            try {

                System.out.println("Pilih Status Building:");
                System.out.println("1. ACTIVE");
                System.out.println("2. UNDER_CONSTRUCTION");
                System.out.println("3. INACTIVE");
                System.out.print("Pilih status (1-3) : ");

                int statusChoice = input.nextInt();
                input.nextLine();

                switch (statusChoice) {

                    case 1:
                        return Status.ACTIVE;

                    case 2:
                        return Status.UNDER_CONSTRUCTION;

                    case 3:
                        return Status.INACTIVE;

                    default:
                        System.out.println("Status hanya 1 - 3 !");
                }

            } catch (InputMismatchException e) {

                System.out.println("Input harus berupa angka!");
                input.nextLine();
            }
        }
    }


    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Building> Gedung = new ArrayList<>();

        boolean berjalan = true;
        while (berjalan) {
            System.out.println("\n========== MENU BUILDING ==========");
            System.out.println("1. Tambah Cinema");
            System.out.println("2. Tambah Apartment");
            System.out.println("3. Tambah Hospital");
            System.out.println("4. View All Building");
            System.out.println("5. Exit");
            System.out.print("Pilih menu (1-5) : ");
            int pilih = input.nextInt();
            input.nextLine();

            switch (pilih) {
                case 1:
                    try {
                        System.out.print("Masukkan nama gedung: ");
                        String aname = input.nextLine();
                        System.out.print("Masukkan Alamat gedung: ");
                        String aalamat = input.nextLine();
                        System.out.print("Masukkan Jumlah lantai: ");
                        int ajumlahlantai = input.nextInt();
                        if (ajumlahlantai <= 1) {
                            throw new invalidexception("lantai tidak boleh kosong");
                        }
                        System.out.print("pendapatan bulan ini: ");
                        double arevenue = input.nextDouble();
                        if (arevenue <= 0) {
                            throw new invalidexception("Harga != 0 / tidak diisi");
                        }
                        input.nextLine();
                        System.out.print("Status bangunan: ");
                        Status astatus = inputStatus(input);

                        Apartemen apartemen = new Apartemen(aname, aalamat, ajumlahlantai, arevenue, astatus);
                        Gedung.add(apartemen);

                        break;
                    }catch (invalidexception e){
                        System.out.println(e.getMessage());
                        input.nextLine();
                        break;
                    }catch (InputMismatchException s){
                        System.out.println("masukkan angka");
                        input.nextLine();
                        break;
                    }
                case 2:
                    try {
                        System.out.print("Masukkan nama gedung: ");
                        String cname = input.nextLine();
                        System.out.print("Masukkan Alamat gedung: ");
                        String calamat = input.nextLine();
                        System.out.print("Masukkan Jumlah lantai: ");
                        int cjumlahlantai = input.nextInt();
                        if (cjumlahlantai <= 0) {
                            throw new invalidexception("Lantai != 0");
                        }
                        System.out.print("pendapatan bulan ini: ");
                        double crevenue = input.nextDouble();
                        if (crevenue <= 0) {
                            throw new invalidexception("Pendapantan tidak boleh kosong");
                        }
                        System.out.print("Status bangunan: ");
                        input.nextLine();
                        Status cstatus = inputStatus(input);

                        Cinema cinema = new Cinema(cname, calamat, cjumlahlantai, crevenue, cstatus);
                        Gedung.add(cinema);
                        break;
                    }catch (invalidexception e){
                        System.out.println(e.getMessage());
                        input.nextLine();
                        break;
                    }catch (InputMismatchException s){
                        System.out.println("masukkan angka");
                        input.nextLine();
                        break;
                    }
                case 3:
                    System.out.print("Masukkan nama gedung: ");
                    String hname = input.nextLine();
                    System.out.print("Masukkan Alamat gedung: ");
                    String halamat = input.nextLine();
                    System.out.print("Masukkan Jumlah lantai: ");
                    int hjumlahlantai = input.nextInt();
                    System.out.print("Masukkan Jumlah kamr: ");
                    int hjumlahkamar = input.nextInt();
                    input.nextLine();
                    System.out.print("Status bangunan: ");
                    Status hstatus = inputStatus(input);

                    Hospital rumahsakit = new Hospital(hname, halamat, hjumlahlantai, hjumlahkamar);
                    Gedung.add(rumahsakit);
                    break;
                case 4:
                    //tampilkan gedung
                    for (Building b : Gedung) {
                        b.Tampilkangedung();
                        ((Taxable) b).setUcapan();
                    }
                    break;
                case 5:
                    berjalan = false;
                    System.out.println("Terimakasi");
                    break;
                default:
                    System.out.println("inputan yang anda masukkan salah");
            }
        }
        input.close();
    }
}