import java.util.ArrayList;
import java.util.List;

public class Lexer {

    private final String source;
    private final List<Token> tokens = new ArrayList<>();

    private int position = 0;
    private int line = 1;

    // Constructor
    public Lexer(String source) {
        this.source = source;
    }

    // Converts source code into a list of tokens.
    public List<Token> tokenize() {

        tokens.clear();
        position = 0;
        line = 1;

        while (position < source.length()) {

            char current = source.charAt(position);

            // Keep track of line numbers.
            if (current == '\n') {
                line++;
                position++;
            }

            // Ignore spaces and tabs.
            else if (Character.isWhitespace(current)) {
                position++;
            }

            // Recognize keywords and identifiers.
            else if (Character.isLetter(current) || current == '_') {
                readIdentifier();
            }

            // Recognize numeric literals.
            else if (Character.isDigit(current)) {
                readNumber();
            }

            // Recognize string literals.
            else if (current == '"') {
                readString();
            }

            // Recognize operators and punctuation.
            else {
                readSymbol();
            }
        }

        tokens.add(new Token(TokenType.EOF, "", line));

        return new ArrayList<>(tokens);
    }

    // Reads a keyword or identifier.
    private void readIdentifier() {

        int start = position;

        while (position < source.length()) {

            char current = source.charAt(position);

            if (Character.isLetterOrDigit(current) || current == '_') {
                position++;
            } else {
                break;
            }
        }

        String value = source.substring(start, position);
        TokenType type;

        switch (value) {
            case "class":
                type = TokenType.CLASS;
                break;
            case "new":
                type = TokenType.NEW;
                break;
            case "int":
                type = TokenType.INT;
                break;
            case "float":
                type = TokenType.FLOAT;
                break;
            case "void":
                type = TokenType.VOID;
                break;
            case "string":
                type = TokenType.STRING;
                break;
            case "return":
                type = TokenType.RETURN;
                break;
            default:
                type = TokenType.IDENTIFIER;
                break;
        }

        tokens.add(new Token(type, value, line));
    }
    
    // Reads integer and decimal numbers.
    private void readNumber() {

        int start = position;

        while (position < source.length()
                && Character.isDigit(source.charAt(position))) {
            position++;
        }

        // Check for a decimal point.
        if (position + 1 < source.length()
                && source.charAt(position) == '.'
                && Character.isDigit(source.charAt(position + 1))) {

            position++;

            while (position < source.length()
                    && Character.isDigit(source.charAt(position))) {
                position++;
            }
        }

        String value = source.substring(start, position);

        tokens.add(new Token(TokenType.NUMBER, value, line));
    }

    // Reads operators and punctuation.
    private void readSymbol() {

        char current = source.charAt(position);
        TokenType type;

        switch (current) {
            case '+':
                type = TokenType.PLUS;
                break;
            case '-':
                type = TokenType.MINUS;
                break;
            case '*':
                type = TokenType.MULTIPLY;
                break;
            case '/':
                type = TokenType.DIVIDE;
                break;
            case '=':
                type = TokenType.ASSIGN;
                break;
            case '.':
                type = TokenType.DOT;
                break;
            case '{':
                type = TokenType.LEFT_BRACE;
                break;
            case '}':
                type = TokenType.RIGHT_BRACE;
                break;
            case '(':
                type = TokenType.LEFT_PAREN;
                break;
            case ')':
                type = TokenType.RIGHT_PAREN;
                break;
            case ';':
                type = TokenType.SEMICOLON;
                break;
            case ',':
                type = TokenType.COMMA;
                break;
            default:
                throw new IllegalArgumentException(
                    "Unexpected character '" + current
                    + "' at line " + line
                );
        }

        tokens.add(new Token(type, String.valueOf(current), line));

        position++;
    }

    // Reads a string literal enclosed in double quotes.
    private void readString() {

        int start = position;

        // Skip the opening quotation mark.
        position++;

        while (position < source.length()
                && source.charAt(position) != '"') {

            if (source.charAt(position) == '\n'
                    || source.charAt(position) == '\r') {
                throw new IllegalArgumentException(
                    "Unterminated string at line " + line
                );
            }

            position++;
        }

        // Check for a missing closing quotation mark.
        if (position >= source.length()) {
            throw new IllegalArgumentException(
                "Unterminated string at line " + line
            );
        }

        // Include the closing quotation mark.
        position++;

        String value = source.substring(start, position);

        tokens.add(new Token(TokenType.STRING_LITERAL, value, line));
    }
}