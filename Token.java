public class Token {

    private final TokenType type;
    private final String value;
    private final int line;

    // Constructor
    public Token(TokenType type, String value, int line) {
        this.type = type;
        this.value = value;
        this.line = line;
    }

    public TokenType getType() {
        return type;
    }

    public String getValue() {
        return value;
    }

    public int getLine() {
        return line;
    }

    // Returns a readable representation of the token.
    @Override
    public String toString() {
        return type + " (" + value + ") at line " + line;
    }
}