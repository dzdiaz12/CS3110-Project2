public enum TokenType {

    // Keywords
    CLASS,
    NEW,
    INT,
    FLOAT,
    VOID,
    STRING,
    RETURN,

    // Operators
    PLUS,
    MINUS,
    MULTIPLY,
    DIVIDE,
    ASSIGN,
    DOT,

    // Punctuation
    LEFT_BRACE,
    RIGHT_BRACE,
    LEFT_PAREN,
    RIGHT_PAREN,
    SEMICOLON,
    COMMA,

    // Identifiers and literals
    IDENTIFIER,
    NUMBER,
    STRING_LITERAL,

    // End of input
    EOF
}