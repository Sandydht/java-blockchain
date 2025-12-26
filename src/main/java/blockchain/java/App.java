package blockchain.java;

import java.util.ArrayList;
import java.util.Date;

public class App {
    public static ArrayList<Block> blockchain = new ArrayList<Block>();

    public static void main(String[] args) {
        blockchain.add(new Block("Genesis Block", "0"));
        blockchain.add(new Block("Transaction: Budi sent 10 coin to Ani", blockchain.get(blockchain.size()-1).getHash()));
        blockchain.add(new Block("Transaction: Ani sent 5 coin to Caca", blockchain.get(blockchain.size()-1).getHash()));

        for (Block block : blockchain) {
            System.out.println("Hash: " + block.getHash());
            System.out.println("Previous hash: " + block.getPreviousHash());
            System.out.println("Data: " + block.getData());
            System.out.println("Timestamp: " + new Date(block.getTimeStamp()));
            System.out.println("---");
        }
    }
}
