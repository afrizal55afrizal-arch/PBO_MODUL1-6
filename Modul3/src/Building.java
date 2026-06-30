public class Building {
    protected String name;
    protected String alamat;
    protected int jumlahlantai;

    public Building(String name, String alamat, int jumlahlantai){
        this.name = name;
        this.alamat = alamat;
        this.jumlahlantai = jumlahlantai;
    }

    public void Tampilkangedung(){
            System.out.println("====================");
            System.out.println("Name Gedung "+name);
            System.out.println("Alamat Gedung "+alamat);
            System.out.println("Jumlah Lantai "+jumlahlantai);
            System.out.println("=====================");

    }

}
