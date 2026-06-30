public class Cinema extends Building{
    private double revenue;

    public Cinema(String name, String alamat, int jumlahlantai){
        super(name,alamat,jumlahlantai);
    }
    public void PendapantanBulanan(){

    }
    public void Tampilkangedung(){
        System.out.println("====================");
        System.out.println("Nama Rumah Cinema "+name);
        System.out.println("Alamat Rumah Cinema "+alamat);
        System.out.println("Jumlah Lantai "+jumlahlantai);
        System.out.println("=====================");
    }
}
