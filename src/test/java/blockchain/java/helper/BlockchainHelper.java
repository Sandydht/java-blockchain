package blockchain.java.helper;

import blockchain.java.Block;

import java.util.ArrayList;

public class BlockchainHelper {
    private final ArrayList<Block> blockchain;

    public BlockchainHelper(ArrayList<Block> blockchain) {
        this.blockchain = blockchain;
    }

    public Boolean isChainValid() {
        Block currentBlock;
        Block previousBlock;

        for (int i = 1; i < blockchain.size(); i++) {
            currentBlock = blockchain.get(i);
            previousBlock = blockchain.get(i - 1);

            if (!currentBlock.getHash().equals(currentBlock.calculateHash())) {
                return false;
            }

            if (!currentBlock.getPreviousHash().equals(previousBlock.getHash())) {
                return false;
            }
        }

        return true;
    }

    public Boolean isChainValidAfterTampering(Integer index, String fakeData) {
        blockchain.get(index).setData(fakeData);
        return isChainValid();
    }
}
