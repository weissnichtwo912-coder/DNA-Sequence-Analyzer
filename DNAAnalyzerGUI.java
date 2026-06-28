import java.awt.*;
import javax.swing.*;

abstract class Sequence {
    protected String sequence = "";

    public abstract boolean load(String s);
    public abstract String getSequence();

    protected boolean isValid(char c) {
        c = Character.toUpperCase(c);
        return c == 'A' || c == 'T' || c == 'C' || c == 'G';
    }
}

class DNASequence extends Sequence {

    @Override
    public boolean load(String s) {
        s = s.toUpperCase();
        for (char c : s.toCharArray()) {
            if (!isValid(c)) return false;
        }
        sequence = s;
        return true;
    }

    @Override
    public String getSequence() {
        return sequence;
    }

    public String complementary() {
        StringBuilder comp = new StringBuilder();
        for (char c : sequence.toCharArray()) {
            switch (c) {
                case 'A': comp.append("T"); break;
                case 'T': comp.append("A"); break;
                case 'C': comp.append("G"); break;
                case 'G': comp.append("C"); break;
            }
        }
        return comp.toString();
    }

    public String reverseComplement() {
        StringBuilder rev = new StringBuilder(sequence).reverse();
        StringBuilder rc = new StringBuilder();
        for (char c : rev.toString().toCharArray()) {
            switch (c) {
                case 'A': rc.append("T"); break;
                case 'T': rc.append("A"); break;
                case 'C': rc.append("G"); break;
                case 'G': rc.append("C"); break;
            }
        }
        return rc.toString();
    }

    public int[] frequency() {
        int[] f = new int[4];
        for (char c : sequence.toCharArray()) {
            if (c == 'A') f[0]++;
            else if (c == 'T') f[1]++;
            else if (c == 'C') f[2]++;
            else if (c == 'G') f[3]++;
        }
        return f;
    }

    public double gcContent() {
        int[] f = frequency();
        int total = sequence.length();
        return ((f[2] + f[3]) * 100.0) / total;
    }

    public boolean isPalindrome() {
        return sequence.equals(reverseComplement());
    }
}

class Analyzer extends DNASequence {
    public String summary() {
        int[] f = frequency();
        return  
            "Original: " + sequence + "\n" +
            "Complementary: " + complementary() + "\n" +
            "Reverse Complement: " + reverseComplement() + "\n" +
            "Frequency →  A:" + f[0] + "  T:" + f[1] + "  C:" + f[2] + "  G:" + f[3] + "\n" +
            "GC Content: " + gcContent() + "%\n" +
            "Palindrome: " + (isPalindrome() ? "YES" : "NO") + "\n";
    }
}

public class DNAAnalyzerGUI {

    private JFrame frame;
    private JTextField input;
    private JTextArea output;
    private Analyzer analyzer;

    public DNAAnalyzerGUI() {
        analyzer = new Analyzer();
        buildGUI();
    }

    private JButton styledButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        return btn;
    }

    private void buildGUI() {
        frame = new JFrame("DNA Analyzer - OOP Java Project");
        frame.setSize(600, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        JPanel header = new JPanel();
        header.setBackground(new Color(52, 152, 219));
        JLabel title = new JLabel("DNA Sequence Analyzer");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        header.add(title);

        JPanel top = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 15));
        top.setBackground(new Color(236, 240, 241));

        input = new JTextField(22);
        input.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        input.setBorder(BorderFactory.createLineBorder(new Color(52, 152, 219), 2));

        JButton load = styledButton("Load", new Color(46, 204, 113));
        JButton analyze = styledButton("Analyze", new Color(52, 152, 219));

        top.add(new JLabel("Enter DNA:"));
        top.add(input);
        top.add(load);
        top.add(analyze);

        output = new JTextArea();
        output.setFont(new Font("Consolas", Font.PLAIN, 15));
        output.setEditable(false);
        output.setMargin(new Insets(10, 10, 10, 10));
        output.setBorder(BorderFactory.createLineBorder(new Color(41, 128, 185), 2));

        JScrollPane scroll = new JScrollPane(output);
        scroll.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        frame.add(header, BorderLayout.NORTH);
        frame.add(top, BorderLayout.CENTER);
        frame.add(scroll, BorderLayout.SOUTH);

        load.addActionListener(e -> loadSeq());
        analyze.addActionListener(e -> analyzeSeq());

        frame.setVisible(true);
    }

    private void loadSeq() {
        String s = input.getText().trim();
        if (analyzer.load(s)) {
            output.setText("✔ Sequence Loaded Successfully:\n" + analyzer.getSequence());
        } else {
            output.setText("✖ Invalid DNA Sequence! Use ONLY A, T, C, G.");
        }
    }

    private void analyzeSeq() {
        output.setText(analyzer.summary());
    }

    public static void main(String[] args) {
        new DNAAnalyzerGUI();
    }
}
