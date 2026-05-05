public abstract class Konsumsi{
    private String nama;
    private int harga;
    
    public Konsumsi(String nama, int harga){
        this.nama = nama;
        this.harga = harga;
    }

    public int getHarga(){
        return harga;
    }

    public abstract void out();

    public void infoBarang(){
        System.out.println("Nama produk: " + nama);
        System.out.println("Harga: " + harga);
        out();
    }
}
