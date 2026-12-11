 import java.util.List;
 import java.nio.file.Files;
 import java.nio.file.Path;
 import java.io.IOException;
 
 public class ParserTest {
 
     public static void main(String[] args) throws IOException {
 
         List<String> cases = Files.readAllLines(
                 Path.of("tests/cases.txt"));
 
         int passed = 0;
         int total = 0;
 
         for (String test : cases) {
 
             if (test.trim().isEmpty()) {
                 continue;
             }
 
             String[] parts = test.split("\\|", 3);
 
             String expected = parts[0];
             String name = parts[1];
             String source = parts[2];
 
             String actual;
             String message = "";
 
             total++;
 
             try {
                 Lexer lexer = new Lexer(source);
                 Parser parser = new Parser(lexer.tokenize());
 
                 parser.parse();
 
                 actual = "VALID";
 
             } catch (IllegalArgumentException e) {
                 actual = "INVALID";
                 message = e.getMessage();
             }
 
             boolean success = expected.equals(actual);
 
             if (success) {
                 passed++;
             }
 
             System.out.println("Test " + total + ": " + name);
             System.out.println("Expected: " + expected);
             System.out.println("Actual: " + actual);
             System.out.println("Result: " + (success ? "PASS" : "FAIL"));
 
             if (!message.isEmpty()) {
                 System.out.println("Error: " + message);
             }
 
             System.out.println("--------------------------------");
         }
 
         System.out.println("Tests passed: " + passed + "/" + total);
 
         if (passed != total) {
             System.exit(1);
         }
     }
 }