import java.util.ArrayList;

public class Konsumen {
    private String nama;
    private int uang;
    
    ArrayList<Konsumsi> konsumsi = new ArrayList<>();

    public void addKonsumsi(Konsumsi ki){
        konsumsi.add(ki);
    }

    public void bayarTagihan(int tagihan){
        if(uang>=tagihan){
            uang =- tagihan;
            System.out.println("Tagihan dibayar");
        }else{
            int bon = tagihan-uang;
            System.out.println("Konsumen nge bon sejumlah:  " + bon);
        }
        
    }
}
