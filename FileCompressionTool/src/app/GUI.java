package FileCompressionTool.src.app;

import java.io.File;
import java.io.IOException;

import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

import FileCompressionTool.src.huffman.HuffmanCompressor;

public class GUI extends JFrame{

    JButton compressButton,
            decompressButton;
    
    JFileChooser fileChooser;
    HuffmanCompressor compressor;

    public GUI() {
        super("Huffman file Compression Tool");

        compressor = new HuffmanCompressor();
        fileChooser = new JFileChooser();

        compressButton = new JButton("Compress");
        decompressButton = new JButton("Decompress");

        compressButton.addActionListener(e -> compressFile()); 
        decompressButton.addActionListener(e -> decompressFile());
    }

    private void compressFile() {
        if (fileChooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            File inputFile = fileChooser.getSelectedFile();
            File outputFile = new File("output/" + inputFile.getName() + ".huff");
            try {
                compressor.compress(inputFile, outputFile);
                JOptionPane.showMessageDialog(this, "File compressed to " + outputFile.getName());
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
    }

    private void decompressFile() {
        if (fileChooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            File inputFile = fileChooser.getSelectedFile();
            File outputFile = new File("output/" + inputFile.getName().replace(".huff", ".txt"));
            try {
                compressor.decompress(inputFile, outputFile);
                JOptionPane.showMessageDialog(this, "File decompressed to " + outputFile.getName());
            } catch (IOException | ClassNotFoundException ex) {
                ex.printStackTrace();
            }
        }
    }
}
