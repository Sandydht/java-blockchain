package blockchain.java;

import blockchain.java.util.StringUtil;
import java.util.Date;

public class Block {
    private final String hash;
    private final String previousHash;
    private String data;
    private final long timeStamp;

    public Block(String data, String previousHash) {
        this.data = data;
        this.previousHash = previousHash;
        this.timeStamp = new Date().getTime();
        this.hash = calculateHash();
    }

    public String calculateHash() {
        String input = previousHash + timeStamp + data;
        return StringUtil.applySha256(input);
    }

    public String getHash() {
        return hash;
    }

    public String getPreviousHash() {
        return previousHash;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public long getTimeStamp() {
        return timeStamp;
    }
}
