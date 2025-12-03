package org.example;

import java.util.ArrayList;
import com.google.gson.GsonBuilder;

public class Blockchain {

    public static ArrayList<Block> blockchain = new ArrayList<Block>();

    public static void main(String[] args) {
        blockchain.add(new Block("Hi i'm the first block", "0"));

        blockchain.add(new Block("I'm in the second block", blockchain.get(blockchain.size()-1).hash));

        blockchain.add(new Block("Hey, i'm in the third block", blockchain.get(blockchain.size()-1).hash));

        String blockchainJson = new GsonBuilder().setPrettyPrinting().create().toJson(blockchain);
        System.out.println(blockchainJson);
    }

}
