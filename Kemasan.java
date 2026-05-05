public class Kemasan extends Konsumsi{
    private String expiredDate;

    public Kemasan(String nama, int harga, String exp){
        super(nama, harga);
        expiredDate = exp;
    }

    public void out(){
        System.out.println("Expired date: " + expiredDate);
    }
}
