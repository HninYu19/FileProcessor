import java.io.*;

public class FileProcessor {

  public static void main(String[] args) {
    String inputFile = "input.txt";
    String outputFile = "output.txt";

    try {
      // Read and process the file
      FileStats stats = processFile(inputFile);
      // Write the results to output file
      writeResults(outputFile, stats, inputFile);
      System.out.println("File processing completed successfully.");
      System.out.println("Results written to: " + outputFile);
    } catch (IOException e) {
      System.err.println("Error processing files: " + e.getMessage());
    }
  }

  public static FileStats processFile(String filename) throws IOException {
    int lineCount = 0;
    int wordCount = 0;
    int charCount = 0;

    try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
      String line;
      while ((line = reader.readLine()) != null) {
        lineCount++;
        charCount += line.length();
        // Simple word splitting - splits on whitespace
        String[] words = line.split("\\s+");
        wordCount += words.length;
        // Adjust for empty lines
        if (line.trim().isEmpty()) {
          wordCount--;
        }
      }
    }
    return new FileStats(lineCount, wordCount, charCount);
  }

  public static void writeResults(String filename, FileStats stats, String inputFilename) throws IOException {
    try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
      writer.write("File Processing Report\n");
      writer.write("=====================\n\n");
      writer.write("Input file: " + inputFilename + "\n\n");
      writer.write("Statistics:\n");
      writer.write("- Lines: " + stats.getLineCount() + "\n");
      writer.write("- Words: " + stats.getWordCount() + "\n");
      writer.write("- Characters: " + stats.getCharCount() + "\n\n");
      writer.write("End of report");
    }
  }
  // Helper class to store file statistics
  static class FileStats {
    private final int lineCount;
    private final int wordCount;
    private final int charCount;

    public FileStats(int lineCount, int wordCount, int charCount) {
      this.lineCount = lineCount;
      this.wordCount = wordCount;
      this.charCount = charCount;
    }
    public int getLineCount() { return lineCount; }
    public int getWordCount() { return wordCount; }
    public int getCharCount() { return charCount; }
  }
}