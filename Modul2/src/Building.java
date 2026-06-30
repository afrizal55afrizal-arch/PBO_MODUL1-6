public class Building {
    //Atribut dengan encapsulation
    private String Name;
    private String Alamat;
    private int Lantai;
    private static int jumlahbuilding = 0;
    public Building(String Name,String Alamat, int Lantai){
        this.Name = Name;
        this.Alamat = Alamat;
        this.Lantai = Lantai;
        jumlahbuilding++;
    }


    //method
    // Getter
    public String getName(){
        return Name;
    }
    public String getAlamat(){
        return Alamat;
    }
    public int getLantai(){
        return Lantai;
    }
    //setter
    public void setName(String Name){
        this.Name = Name;
    }
    public void setAlamat(String Alamat){
        this.Alamat = Alamat;
    }
    public void setLantai(int Lantai){
        this.Lantai = Lantai;
    }

    public void display(){
        System.out.println("====Data Gedung====");
        System.out.println("Nama Gedung: "+getName());
        System.out.println("Alamat Gedung: "+getAlamat());
        System.out.println("Junlah Lantai: "+getLantai());
        System.out.println("====================");
    }


    public static int Jumlahbuilding(){
        return jumlahbuilding;
    }
}
