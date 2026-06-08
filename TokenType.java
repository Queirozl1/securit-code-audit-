package lexer;

public enum TokenType {
   AUDITORIA,
   DEFINIR,
   EXECUTAR,
   FIM,
   REGRA,
   NIVEL,
   SE,
   ACAO,
   BAIXA,
   MEDIA,
   ALTA,
   CRITICA,
   AND,
   OR,
   CONTAINS,
   EQUALS,
   MATCHES,
   NOT,
   REJEITAR,
   NOTIFICAR,
   SOLICITAR_MFA,
   LOG_ERROR,
   TOKEN,
   SCOPE,
   USER_ROLE,
   FILE_TYPE,
   PERMISSION,
   IDENTIFIER,
   STRING,
   SEMICOLON,
   EOF;

   private TokenType() {
   }
}
