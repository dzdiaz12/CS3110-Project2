 import java.util.Scanner;
 import java.util.List;
 import java.nio.file.Files;
 import java.nio.file.Path;
 import java.io.IOException;
 
 public class Main {
 
     public static void main(String[] args) {
 
         String source;
 
         try {
             // Read source code from a file if provided.
             if (args.length > 0) {
                 source = Files.readString(Path.of(args[0]));
             } else {
                 // Otherwise, accept source code from the terminal.
                 Scanner scanner = new Scanner(System.in);
                 StringBuilder input = new StringBuilder();
 
                 System.out.println("Class Definition Syntax Checker");
                 System.out.println("-------------------------------");
                 System.out.println("Enter your source code.");
                 System.out.println("Type END on a new line when finished.\n");
 
                 while (scanner.hasNextLine()) {
                     String line = scanner.nextLine();
 
                     if (line.trim().equals("END")) {
                         break;
                     }
 
                     input.append(line).append("\n");
                 }
 
                 source = input.toString();
                 scanner.close();
             }
 
             // Convert source code into tokens.
             Lexer lexer = new Lexer(source);
             List<Token> tokens = lexer.tokenize();
 
             // Validate tokens against the grammar.
             Parser parser = new Parser(tokens);
             parser.parse();
 
             System.out.println("\nResult: VALID");
             System.out.println("The program follows the grammar.");
 
         } catch (IllegalArgumentException e) {
             System.out.println("\nResult: INVALID");
             System.out.println("Syntax Error: " + e.getMessage());
 
         } catch (IOException e) {
             System.out.println("File Error: " + e.getMessage());
         }
     }
 }