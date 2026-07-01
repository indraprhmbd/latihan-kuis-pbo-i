package kopikita;

/**
 * Abstract class PesananKopi sebagai fondasi semua jenis pesanan
 * Tidak dapat dibuat objek secara langsung (abstract)
 * Memiliki method abstract hitungTotalHarga()
 */
public abstract class PesananKopi {
    protected String namaKopi;
    protected double hargaDasar;
    
    /**
     * Constructor PesananKopi
     * @param namaKopi Nama kopi
     * @param hargaDasar Harga dasar pesanan
     * @throws DataPesananTidakValidException jika hargaDasar <= 0
     */
    public PesananKopi(String namaKopi, double hargaDasar) throws DataPesananTidakValidException {
        if (hargaDasar <= 0) {
            throw new DataPesananTidakValidException("Harga dasar tidak boleh 0 atau negatif");
        }
        this.namaKopi = namaKopi;
        this.hargaDasar = hargaDasar;
    }
    
    /**
     * Method abstract untuk menghitung total harga
     * @return total harga pesanan
     */
    public abstract double hitungTotalHarga();
    
    // Getter methods
    public String getNamaKopi() {
        return namaKopi;
    }
    
    public double getHargaDasar() {
        return hargaDasar;
    }
}
