package kopikita;

/**
 * Class Pelanggan dengan encapsulation
 * Atribut: idPelanggan (auto-generated), nama, nomorMeja
 */
public class Pelanggan {
    private String idPelanggan;
    private String nama;
    private String nomorMeja;
    
    // Counter statis untuk auto-generate ID
    private static int counter = 0;
    
    /**
     * Constructor Pelanggan
     * @param nama Nama pelanggan
     * @param nomorMeja Nomor meja pelanggan
     */
    public Pelanggan(String nama, String nomorMeja) {
        counter++;
        this.idPelanggan = "C" + String.format("%03d", counter);
        this.nama = nama;
        this.nomorMeja = nomorMeja;
    }
    
    // Getter methods (encapsulation)
    public String getIdPelanggan() {
        return idPelanggan;
    }
    
    public String getNama() {
        return nama;
    }
    
    public String getNomorMeja() {
        return nomorMeja;
    }
    
    // Setter methods (encapsulation)
    public void setNama(String nama) {
        this.nama = nama;
    }
    
    public void setNomorMeja(String nomorMeja) {
        this.nomorMeja = nomorMeja;
    }
}
