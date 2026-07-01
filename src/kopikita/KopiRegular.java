package kopikita;

/**
 * Class KopiRegular - pesanan kopi regular
 * Total harga = hargaDasar
 * Tidak bisa di-refill
 */
public class KopiRegular extends PesananKopi {
    
    public KopiRegular(double hargaDasar) throws DataPesananTidakValidException {
        super("Kopi Regular", hargaDasar);
    }
    
    @Override
    public double hitungTotalHarga() {
        return hargaDasar;
    }
}
