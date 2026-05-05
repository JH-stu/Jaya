public class Dimasak extends Konsumsi{
    private double rating;

    public Dimasak(String nama, int harga, double rating){
        super(nama, harga);
        this.rating = rating;
    }

    public void out(){
        System.out.println("Rating: " + rating);
    }
}
