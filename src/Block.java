import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

public class Block {

    // Block attributes
    private final int index;
    private final long timestamp;
    private String data;
    private final String prevHash;

    private long nonce;
    private String hash;

    // Constructor
    public Block(int index, String data, String prevHash) {

        this.index = index;
        this.timestamp = System.currentTimeMillis();
        this.data = data;
        this.prevHash = prevHash;

        this.nonce = 0;
        this.hash = calculateHash();
    }

    // Generate SHA-256 hash
    public String calculateHash() {

        String input = index + timestamp + data + prevHash + nonce;

        try {

            MessageDigest digest =
                    MessageDigest.getInstance("SHA-256");

            byte[] hashBytes = digest.digest(
                    input.getBytes(StandardCharsets.UTF_8)
            );

            return HexFormat.of().formatHex(hashBytes);

        } catch (NoSuchAlgorithmException e) {

            throw new IllegalStateException(
                    "SHA-256 algorithm not available", e
            );
        }
    }

    // Mining logic
    public void mineBlock(int difficulty) {

        String target = "0".repeat(difficulty);

        while (!hash.startsWith(target)) {

            nonce++;
            hash = calculateHash();
        }

        System.out.println("Block mined: " + hash);
    }

    // Getters
    public int getIndex() {
        return index;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public String getData() {
        return data;
    }

    public String getPrevHash() {
        return prevHash;
    }

    public long getNonce() {
        return nonce;
    }

    public String getHash() {
        return hash;
    }

    // Used for tampering demonstration
    public void setData(String data) {
        this.data = data;
    }
}
