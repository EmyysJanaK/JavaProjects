package FileCompressionTool.src.huffman;

import java.util.Map;
import java.util.PriorityQueue;

public class HuffmanTreeBuilder {
    
    public static HuffmanNode buildTree(Map<Character, Integer> frequencyMap) {

        PriorityQueue<HuffmanNode> priorityQueue = new PriorityQueue<>();

        for(var entry : frequencyMap.entrySet()) {
            char character = entry.getKey();
            int frequency = entry.getValue();
            priorityQueue.offer(new HuffmanNode(character, frequency));
        }

        while(priorityQueue.size() > 1) {

            HuffmanNode left = priorityQueue.poll();
            HuffmanNode right = priorityQueue.poll();
            HuffmanNode merged = new HuffmanNode('\0', left.frequency + right.frequency);
            merged.left = left;
            merged.right = right;
            priorityQueue.add(merged);
        }
        return priorityQueue.poll(); //root of the Huffmantree
    }

    public static void Generator(HuffmanNode root, String code, Map<Character, String> huffmanCodes) {
        if (root == null) {
            return;
        }
        if (root.isLeaf()) {
            huffmanCodes.put(root.character, code);
        }
        Generator(root.left, code + "0", huffmanCodes);
        Generator(root.right, code + "1", huffmanCodes);
    }
}
