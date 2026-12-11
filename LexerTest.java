import java.util.List;

public class LexerTest {

    public static void main(String[] args) {

        String source = "float x = 3.14;";

        Lexer lexer = new Lexer(source);

        try {
            List<Token> tokens = lexer.tokenize();

            for (Token token : tokens) {
                System.out.println(token);
            }

            System.out.println("\nTokenization successful.");

        } catch (IllegalArgumentException e) {
            System.out.println("Lexer Error: " + e.getMessage());
        }
    }
}