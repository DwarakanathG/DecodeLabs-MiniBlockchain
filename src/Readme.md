# DecodeLabs Mini-Blockchain

A simple blockchain implementation developed in **Java 21** as part of the DecodeLabs Blockchain Technology Internship – Project 01.

## Project Overview

This project demonstrates the fundamental concepts of blockchain technology by implementing a simplified blockchain from scratch.

It uses SHA-256 cryptographic hashing, Proof of Work mining, previous-hash linking and blockchain integrity validation.

## Objectives

- Understand blockchain data structures.
- Implement SHA-256 cryptographic hashing.
- Develop a basic Proof of Work mechanism.
- Establish connections between consecutive blocks.
- Validate blockchain integrity.
- Demonstrate tampering detection.

## Technology Stack

- **Language:** Java 21
- **Cryptographic Algorithm:** SHA-256
- **Data Structures:** Java Collections Framework
- **IDE:** Visual Studio Code

## Project Structure

```text
DecodeLabs-MiniBlockchain/
│
├── src/
│   ├── Block.java
│   ├── Blockchain.java
│   └── Main.java
│
├── .gitignore
└── README.md
```

## Implemented Features

1. Block creation with index, timestamp, transaction data, previous hash, current hash and nonce.
2. SHA-256 hash generation.
3. Genesis block initialization.
4. Proof of Work mining with a difficulty of four leading zeros.
5. Blockchain construction using Java ArrayList.
6. Previous-hash linkage between blocks.
7. Blockchain integrity validation.
8. Tampering detection through hash recalculation and chain-link verification.

## How to Run

### Compile

```bash
javac -d out src/*.java
```

### Execute

```bash
java -cp out Main
```

## Demonstration

The program creates a Genesis Block and three additional transaction blocks.

It then:

- Displays the complete blockchain.
- Validates the original chain.
- Modifies a transaction in Block 1.
- Revalidates the blockchain to demonstrate tampering detection.

## Learning Outcomes

- Cryptographic hashing
- Proof of Work consensus mechanism
- Blockchain data structures
- Hash-linked block architecture
- Blockchain integrity and tampering detection

## Internship Details

- **Organization:** DecodeLabs
- **Program:** Blockchain Technology Internship
- **Batch:** 2026
- **Project:** Project 01 – Building a Mini-Blockchain

**Status:** Core implementation completed; final testing and documentation in progress.
