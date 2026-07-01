package kopikita;

/**
 * Class KopiSpesial - pesanan kopi spesial
 * Total harga = hargaDasar + 10000
 * Bisa di-refill (mengimplementasikan interface Refill)
 */
public class KopiSpesial extends PesananKopi implements Refill {
    
    public KopiSpesial(double hargaDasar) throws DataPesananTidakValidException {
        super("Kopi Spesial", hargaDasar);
    }    
    
    @Override
    public double hitungTotalHarga() {
        return hargaDasar + 10000;
    }
    
    @Override
    public void cetakInfoRefill() {
        System.out.println("Gratis Refill Sekali KopiKita");
    }
}
