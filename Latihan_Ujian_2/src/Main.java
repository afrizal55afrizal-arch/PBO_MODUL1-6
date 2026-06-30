class demo {
    public void cekusia(int usia) throws Exception {
        if (usia < 18) {
            throw new Exception("usia kurang dai 18");
        }
    }

    public void cekganjil(int bil) throws Exception {
        if (bil % 2 == 0) {
            throw new Exception("angka bukan ganjil");
        }
    }
}
    public class Main{
        public static void main(String[] args){
            demo uji = new demo();

            try {
                uji.cekganjil(5);
                System.out.println("tidak ada error");
            }catch (Exception e){
                System.out.println("error bukan ganjil");
            } finally {
                System.out.println("terimakasih");
            }

        }
    }
