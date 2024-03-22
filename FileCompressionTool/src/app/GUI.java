package FileCompressionTool.src.app;

import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;

import FileCompressionTool.src.huffman.HuffmanCompressor;

public class GUI extends JFrame{

    JButton compressButton,
            decompressButton;
    
    JFileChooser fileChooser;
    HuffmanCompressor compressor;
    
}
