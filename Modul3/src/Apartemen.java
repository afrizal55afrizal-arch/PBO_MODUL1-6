public class Apartemen extends Building{
    public Apartemen(String name, String alamat, int jumlahlantai){
        super(name,alamat,jumlahlantai);
    }
    public void PendapantanBulanan(){
    }
    public void Tampilkangedung(){
        System.out.println("====================");
        System.out.println("Name Apartemen "+name);
        System.out.println("Alamat Apartemen "+alamat);
        System.out.println("Jumlah Lantai "+jumlahlantai);
        System.out.println("=====================");
    }

}
