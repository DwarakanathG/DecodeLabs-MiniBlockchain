public class Main {

    public static void main(String[] args) {

        // Step 1: Initialize blockchain
        System.out.println("Initializing Mini-Blockchain...");

        Blockchain blockchain = new Blockchain(4);

        // Step 2: Add three transaction blocks
        System.out.println("\nAdding transaction blocks...");

        blockchain.addBlock("Alice sends 10 BTC to Bob");

        blockchain.addBlock("Bob sends 5 BTC to Charlie");

        blockchain.addBlock("Charlie sends 2 BTC to David");

        // Step 3: Display blockchain
        System.out.println("\n========== BLOCKCHAIN ==========");

        blockchain.displayChain();

        // Step 4: Validate blockchain
        System.out.println("\n========== VALIDATION ==========");

        if (blockchain.validateChain()) {
            System.out.println("Blockchain is VALID.");
        } else {
            System.out.println("Blockchain is INVALID.");
        }

        // Step 5: Demonstrate tampering
        System.out.println("\n========== TAMPERING TEST ==========");

        System.out.println("Modifying Block 1 transaction...");

        blockchain.getBlock(1).setData(
                "Alice sends 1000 BTC to Bob"
        );

        // Step 6: Validate again
        if (blockchain.validateChain()) {
            System.out.println("Blockchain is VALID.");
        } else {
            System.out.println("Blockchain is INVALID.");
        }
    }
}
