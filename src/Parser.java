import java.util.List;

public class Parser {
 
     private final List<Token> tokens;
     private int position = 0;
 
     public Parser(List<Token> tokens) {
         this.tokens = tokens;
     }
 
     // Validates the entire input program.
     public void parse() {
         position = 0;
 
         parseClassDecl();
         parseObjectCreation();
 
         // At least one method call is required.
         parseMethodCall();
 
         while (!check(TokenType.EOF)) {
             parseMethodCall();
         }
 
         expect(TokenType.EOF);
     }
 
     // Class declaration
     private void parseClassDecl() {
         expect(TokenType.CLASS);
         expect(TokenType.IDENTIFIER);
         expect(TokenType.LEFT_BRACE);
 
         while (isReturnType()) {
             parseMethodDecl();
         }
 
         expect(TokenType.RIGHT_BRACE);
     }
 
     // Method declaration
     private void parseMethodDecl() {
         parseReturnType();
         expect(TokenType.IDENTIFIER);
         expect(TokenType.LEFT_PAREN);
 
         parseParamList();
 
         expect(TokenType.RIGHT_PAREN);
 
         parseBlock();
     }
 
     // Valid return types
     private boolean isReturnType() {
         return check(TokenType.INT)
                 || check(TokenType.FLOAT)
                 || check(TokenType.VOID)
                 || check(TokenType.STRING);
     }
 
     private void parseReturnType() {
         if (isReturnType()) {
             position++;
         } else {
             throw error("Expected a return type");
         }
     }
 
     // Parameter types cannot be void.
     private void parseType() {
         if (check(TokenType.INT)
                 || check(TokenType.FLOAT)
                 || check(TokenType.STRING)) {
             position++;
         } else {
             throw error("Expected a parameter type");
         }
     }
 
     // Parameter list
     private void parseParamList() {
         if (check(TokenType.RIGHT_PAREN)) {
             return;
         }
 
         parseParam();
 
         while (match(TokenType.COMMA)) {
             parseParam();
         }
     }
 
     private void parseParam() {
         parseType();
         expect(TokenType.IDENTIFIER);
     }
 
     // Method body
     private void parseBlock() {
         expect(TokenType.LEFT_BRACE);
 
         while (!check(TokenType.RIGHT_BRACE)
                 && !check(TokenType.EOF)) {
             parseStatement();
         }
 
         expect(TokenType.RIGHT_BRACE);
     }
 
     // Determines which statement rule to use.
     private void parseStatement() {
         if (check(TokenType.RETURN)) {
             parseReturnStmt();
         } else if (check(TokenType.IDENTIFIER)) {
             if (lookAhead(TokenType.ASSIGN)) {
                 parseAssignment();
             } else if (lookAhead(TokenType.DOT)) {
                 parseMethodCall();
             } else {
                 throw error("Expected assignment or method call");
             }
         } else {
             throw error("Expected a statement");
         }
     }
 
     // Assignment statement
     private void parseAssignment() {
         expect(TokenType.IDENTIFIER);
         expect(TokenType.ASSIGN);
 
         parseExpression();
 
         expect(TokenType.SEMICOLON);
     }
 
     // Return statement
     private void parseReturnStmt() {
         expect(TokenType.RETURN);
 
         if (!check(TokenType.SEMICOLON)) {
             parseExpression();
         }
 
         expect(TokenType.SEMICOLON);
     }
 
     // Addition and subtraction
     private void parseExpression() {
         parseTerm();
 
         while (check(TokenType.PLUS)
                 || check(TokenType.MINUS)) {
             position++;
             parseTerm();
         }
     }
 
     // Multiplication and division
     private void parseTerm() {
         parseFactor();
 
         while (check(TokenType.MULTIPLY)
                 || check(TokenType.DIVIDE)) {
             position++;
             parseFactor();
         }
     }
 
     // Identifiers, literals and nested expressions
     private void parseFactor() {
         if (match(TokenType.IDENTIFIER)
                 || match(TokenType.NUMBER)
                 || match(TokenType.STRING_LITERAL)) {
             return;
         }
 
         if (match(TokenType.LEFT_PAREN)) {
             parseExpression();
             expect(TokenType.RIGHT_PAREN);
             return;
         }
 
         throw error("Expected an expression");
     }
 
     // Object instantiation
     private void parseObjectCreation() {
         expect(TokenType.IDENTIFIER);
         expect(TokenType.IDENTIFIER);
         expect(TokenType.ASSIGN);
         expect(TokenType.NEW);
         expect(TokenType.IDENTIFIER);
         expect(TokenType.LEFT_PAREN);
         expect(TokenType.RIGHT_PAREN);
         expect(TokenType.SEMICOLON);
     }
 
     // Method call, including chained member names.
     private void parseMethodCall() {
         expect(TokenType.IDENTIFIER);
         expect(TokenType.DOT);
         expect(TokenType.IDENTIFIER);
 
         while (match(TokenType.DOT)) {
             expect(TokenType.IDENTIFIER);
         }
 
         expect(TokenType.LEFT_PAREN);
 
         parseArgList();
 
         expect(TokenType.RIGHT_PAREN);
         expect(TokenType.SEMICOLON);
     }
 
     // Method arguments
     private void parseArgList() {
         if (check(TokenType.RIGHT_PAREN)) {
             return;
         }
 
         parseExpression();
 
         while (match(TokenType.COMMA)) {
             parseExpression();
         }
     }
 
     // Checks the current token without consuming it.
     private boolean check(TokenType type) {
         return position < tokens.size()
                 && tokens.get(position).getType() == type;
     }
 
     // Checks and consumes a matching token.
     private boolean match(TokenType type) {
         if (check(type)) {
             position++;
             return true;
         }
 
         return false;
     }
 
     // Requires a specific token.
     private void expect(TokenType type) {
         if (!match(type)) {
             throw error("Expected " + type);
         }
     }
 
     // Checks the next token.
     private boolean lookAhead(TokenType type) {
         return position + 1 < tokens.size()
                 && tokens.get(position + 1).getType() == type;
     }
 
     // Produces a descriptive syntax error.
     private IllegalArgumentException error(String message) {
         if (position >= tokens.size()) {
             return new IllegalArgumentException(
                     message + ", but reached end of input"
             );
         }
 
         Token token = tokens.get(position);
 
         return new IllegalArgumentException(
                 "Line " + token.getLine() + ": "
                 + message + ", but found "
                 + token.getType() + " (" + token.getValue() + ")"
         );
     }
}