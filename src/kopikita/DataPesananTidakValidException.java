package kopikita;

/**
 * Custom exception untuk data pesanan yang tidak valid
 */
public class DataPesananTidakValidException extends Exception {
    
    public DataPesananTidakValidException(String message) {
        super(message);
    }
}
