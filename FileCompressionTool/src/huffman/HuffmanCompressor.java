package FileCompressionTool.src.huffman;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;

public class HuffmanCompressor {
    
    public void compress(File inputFile, File outputFile) throws IOException{

        String content = new String(java.nio.file.Files.readAllBytes(inputFile.toPath()));

        // Step 1: Calculate frequency of each character
        Map<Character, Integer> frequencyMap = new HashMap<>();

        for (char c : content.toCharArray()) {
            frequencyMap.put(c, frequencyMap.getOrDefault(c, 0) + 1);
        }

        // Step 2: Build Huffman Tree
        HuffmanNode root = HuffmanTreeBuilder.buildTree(frequencyMap);

        // Step 3: Generate Huffman Codes
        Map<Character, String> huffmanCodes = new HashMap<>();
        HuffmanTreeBuilder.Generator(root, "", huffmanCodes);

        try(ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(outputFile))) {
            // Write the frequency map and Huffman codes to the output file
            // out.writeObject(frequencyMap);
            out.writeObject(huffmanCodes);

            StringBuilder encoded = new StringBuilder();
            for (char c : content.toCharArray()) {
                encoded.append(huffmanCodes.get(c));
            }

            out.writeUTF(encoded.toString());
        }

        // Step 4: Encode the input string using Huffman Codes
        StringBuilder encodedString = new StringBuilder();
        for (char c : input.toCharArray()) {
            encodedString.append(huffmanCodes.get(c));
        }

        // Output the encoded string and the Huffman codes
        System.out.println("Encoded String: " + encodedString);
        System.out.println("Huffman Codes: " + huffmanCodes);
    }
}
