package lexer;

public class Token {
   private final TokenType type;
   private final String value;
   private final int line;
   private final int column;

   public Token(TokenType var1, String var2, int var3, int var4) {
      this.type = var1;
      this.value = var2;
      this.line = var3;
      this.column = var4;
   }

   public TokenType getType() {
      return this.type;
   }

   public String getValue() {
      return this.value;
   }

   public int getLine() {
      return this.line;
   }

   public int getColumn() {
      return this.column;
   }

   public String toString() {
      String var10000 = String.valueOf(this.type);
      return var10000 + " -> " + this.value + " (" + this.line + ":" + this.column + ")";
   }
}
