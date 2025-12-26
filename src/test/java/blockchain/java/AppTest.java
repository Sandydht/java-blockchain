package blockchain.java;

import blockchain.java.helper.BlockchainHelper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

public class AppTest {
    private ArrayList<Block> blockchain;
    private BlockchainHelper blockchainHelper;

    @BeforeEach
    public void setUp() {
        blockchain = new ArrayList<Block>();
        blockchainHelper = new BlockchainHelper(blockchain);

        blockchain.add(new Block("Genesis Block", "0"));
    }

    @Test
    @DisplayName("should append new block")
    public void testNewBlockAppended() {
        String previousHash = blockchain.get(0).getHash();
        blockchain.add(new Block("Second Transaction", previousHash));

        Assertions.assertEquals(2, blockchain.size());
        Assertions.assertEquals(previousHash, blockchain.get(1).getPreviousHash());
    }

    @Test
    @DisplayName("should valid integrity data")
    public void testBlockchainIntegrityValid() {
        blockchain.add(new Block("Transaction A", blockchain.get(blockchain.size()-1).getHash()));
        blockchain.add(new Block("Transaction B", blockchain.get(blockchain.size()-1).getHash()));

        Assertions.assertTrue(blockchainHelper.isChainValid());
    }

    @Test
    @DisplayName("should invalid integrity data when data change")
    public void testBlockchainIntegrityInvalidatedByDataChange() {
        blockchain.add(new Block("Data", blockchain.get(blockchain.size() - 1).getHash()));

        Assertions.assertFalse(blockchainHelper.isChainValidAfterTampering(1, "Fake Data"), "Blockchain is invalid after data change");
    }
}
