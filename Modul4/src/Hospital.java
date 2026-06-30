public class Hospital extends Building {
    private int Jumlahkamar;

    public Hospital(String name, String alamat, int jumlahlantai, int Jumlahkamar){
        super(name,alamat,jumlahlantai);
        this.Jumlahkamar = Jumlahkamar;
    }
    public void Tampilkangedung(){
        System.out.println("====================");
        System.out.println("Nama Rumah Sakit    :"+name);
        System.out.println("Alamat Rumah Sakit  : "+alamat);
        System.out.println("Jumlah Lantai       :"+jumlahlantai);
        System.out.println("Jumlah kamar        :"+Jumlahkamar);
        System.out.println("Status Bangunan     : "+status);
        System.out.println("=====================");
    }

}
