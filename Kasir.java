import java.util.ArrayList;

public class Kasir {
    ArrayList<Konsumen> konsumen = new ArrayList<>();

    public void addKonsumen(Konsumen kn){
        konsumen.add(kn);
    }

    public int hitungTotal(Konsumen kn){
        int total = 0;
        for (Konsumsi ki : kn.konsumsi){
            total =+ ki.getHarga();
        }
        return total;
    }

    public void tagihBiaya(Konsumen kn){
        kn.bayarTagihan(hitungTotal(kn));
    }
}
