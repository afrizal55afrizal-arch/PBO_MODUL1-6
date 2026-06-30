import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Building[] Gedung = new Building[3];

        Gedung[0] = new Building("police","Malang",12);
        Gedung[1] = new Building("Mbg", "mojokerto", 3);
        Gedung[2] = new Building("UMM", "Malang",5);

        Gedung[0].setAlamat("surabaya");

        Gedung[0].display();
        Gedung[1].display();
        Gedung[2].display();

        System.out.println("jumlah Bangunan = "+Building.Jumlahbuilding());


    }
}