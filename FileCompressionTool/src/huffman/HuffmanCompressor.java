package FileCompressionTool.src.huffman;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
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
    }

    public void decompress(File inputFile, File outputFile) throws IOException, ClassNotFoundException {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(inputFile))) {

            // Read the Huffman codes from the input file
            Map<Character, String> huffmanCodes = (Map<Character, String>) in.readObject();

            for(var entry : huffmanCodes.entrySet()) {
                System.out.println("Character: " + entry.getKey() + ", Code: " + entry.getValue());
            }
            String encodedContent = in.readUTF();

            StringBuilder decodedContent = new StringBuilder();
            StringBuilder currentCode = new StringBuilder();

            for (char bit : encodedContent.toCharArray()) {
                currentCode.append(bit);
                for (Map.Entry<Character, String> entry : huffmanCodes.entrySet()) {
                    if (entry.getValue().equals(currentCode.toString())) {
                        decodedContent.append(entry.getKey());
                        currentCode.setLength(0); // Reset current code
                        break;
                    }
                }
            }

            
            // Write the decoded content to the output file
            java.nio.file.Files.write(outputFile.toPath(), decodedContent.toString().getBytes());
        }
    }
}
