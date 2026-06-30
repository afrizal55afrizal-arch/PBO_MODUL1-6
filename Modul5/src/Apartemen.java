public class Apartemen extends Building implements Taxable{
    private double revenue;
    public Apartemen(String name, String alamat, int jumlahlantai, double revenue, Status status){
        super(name,alamat,jumlahlantai);
        this.revenue = revenue;
        this.status = status;
    }
    @Override
    public void Tampilkangedung(){
        System.out.println("====================");
        System.out.println("Name Apartemen      : "+name);
        System.out.println("Alamat Apartemen    : "+alamat);
        System.out.println("Jumlah Lantai       : "+jumlahlantai);
        System.out.printf("Pendapatan           : %.2f%n", revenue);
        System.out.printf("Total Pajak          : %.2f%n", calculateTax());
        System.out.println("Status Bangunan     : "+status);
        System.out.println("=====================");
    }
    @Override
    public void setUcapan(){
        System.out.println(ucapan);
    }
    @Override
    public double calculateTax(){
        return revenue - (BASE_TAX_RATE * revenue);
    }
}
