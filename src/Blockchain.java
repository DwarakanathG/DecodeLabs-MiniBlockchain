import java.util.ArrayList;
import java.util.List;

public class Blockchain {

    // Blockchain attributes
    private final List<Block> chain;
    private final int difficulty;

    // Constructor
    public Blockchain(int difficulty) {

        this.chain = new ArrayList<>();
        this.difficulty = difficulty;

        // Create the Genesis Block
        Block genesisBlock = new Block(
                0,
                "Genesis Block",
                "0"
        );

        genesisBlock.mineBlock(difficulty);

        chain.add(genesisBlock);
    }

    // Add a new block to the blockchain
    public void addBlock(String data) {

        Block previousBlock = chain.get(chain.size() - 1);

        Block newBlock = new Block(
                chain.size(),
                data,
                previousBlock.getHash()
        );

        newBlock.mineBlock(difficulty);

        chain.add(newBlock);
    }

    // Validate the entire blockchain
    public boolean validateChain() {

        boolean isValid = true;
        String target = "0".repeat(difficulty);

        if (chain.isEmpty()) {
            System.out.println("Blockchain is empty.");
            return false;
        }

    // Check the Genesis Block
        Block genesisBlock = chain.get(0);

        if (genesisBlock.getIndex() != 0) {
            System.out.println("Invalid Genesis Block index.");
            isValid = false;
        }

        if (!genesisBlock.getPrevHash().equals("0")) {
            System.out.println("Invalid Genesis Block previous hash.");
            isValid = false;
        }

        // Validate every block
        for (int i = 0; i < chain.size(); i++) {

            Block currentBlock = chain.get(i);

            // Check 1: Hash integrity
            String calculatedHash = currentBlock.calculateHash();

            if (!currentBlock.getHash().equals(calculatedHash)) {
                System.out.println("Invalid hash at Block " + i);
                isValid = false;
            }

            // Check 2: Proof of Work
            if (!currentBlock.getHash().startsWith(target)) {
                System.out.println("Invalid Proof of Work at Block " + i);
                isValid = false;
            }

            // Check 3: Previous hash linkage
            if (i > 0) {

                Block previousBlock = chain.get(i - 1);

                if (!currentBlock.getPrevHash()
                        .equals(previousBlock.calculateHash())) {

                    System.out.println("Broken chain link at Block " + i);
                    isValid = false;
                }
            }
        }

        return isValid;
    }

    // Display all blocks
    public void displayChain() {

        for (Block block : chain) {

            System.out.println("\n================================");
            System.out.println("Block Index: " + block.getIndex());
            System.out.println("Timestamp: " + block.getTimestamp());
            System.out.println("Data: " + block.getData());
            System.out.println("Previous Hash: " + block.getPrevHash());
            System.out.println("Current Hash: " + block.getHash());
            System.out.println("Nonce: " + block.getNonce());
        }
    }

    // Get a block by index
    public Block getBlock(int index) {
        return chain.get(index);
    }

    // Get blockchain size
    public int getChainSize() {
        return chain.size();
    }
}
