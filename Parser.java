package parser;

import java.util.List;
import lexer.Token;
import lexer.TokenType;

public class Parser {
   private final List<Token> tokens;
   private int current = 0;

   public Parser(List<Token> var1) {
      this.tokens = var1;
   }

   public void parse() {
      this.consumir(TokenType.AUDITORIA);
      this.consumir(TokenType.IDENTIFIER);
      this.consumir(TokenType.DEFINIR);

      while(!this.verificar(TokenType.EXECUTAR)) {
         this.consumir(TokenType.REGRA);
         this.consumir(TokenType.IDENTIFIER);
         this.consumir(TokenType.NIVEL);
         this.avancar();
         this.consumir(TokenType.SE);
         this.avancar();
         this.avancar();
         this.avancar();
         this.consumir(TokenType.ACAO);
         this.avancar();
         this.consumir(TokenType.SEMICOLON);
      }

      this.consumir(TokenType.EXECUTAR);
      this.consumir(TokenType.FIM);
      System.out.println("Analise sintatica concluida com sucesso!");
   }

   private void consumir(TokenType var1) {
      if (this.verificar(var1)) {
         this.avancar();
      } else {
         String var10002 = String.valueOf(var1);
         throw new RuntimeException("Esperado: " + var10002 + " encontrado: " + String.valueOf(this.atual().getType()));
      }
   }

   private boolean verificar(TokenType var1) {
      if (this.isAtEnd()) {
         return false;
      } else {
         return this.atual().getType() == var1;
      }
   }

   private Token avancar() {
      if (!this.isAtEnd()) {
         ++this.current;
      }

      return this.anterior();
   }

   private boolean isAtEnd() {
      return this.atual().getType() == TokenType.EOF;
   }

   private Token atual() {
      return (Token)this.tokens.get(this.current);
   }

   private Token anterior() {
      return (Token)this.tokens.get(this.current - 1);
   }
}
