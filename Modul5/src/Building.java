abstract public class Building {
    protected String name;
    protected String alamat;
    protected int jumlahlantai;
    protected Status status;

    public Building(String name, String alamat, int jumlahlantai){
        this.name = name;
        this.alamat = alamat;
        this.jumlahlantai = jumlahlantai;
    }

    public abstract void Tampilkangedung();

}
