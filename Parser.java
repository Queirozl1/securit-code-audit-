package parser;

import java.util.List;
import lexer.Token;
import lexer.TokenType;

public class Parser {

    private final List<Token> tokens;
    private int current = 0;

    public Parser(List<Token> tokens) {
        this.tokens = tokens;
    }

    public void parse() {

        consumir(TokenType.AUDITORIA);
        consumir(TokenType.IDENTIFIER);
        consumir(TokenType.DEFINIR);

        parseRule(); // 🔥 Processa a regra estruturada

        consumir(TokenType.EXECUTAR);
        consumir(TokenType.FIM);

        System.out.println("✔ Análise sintática concluída com sucesso!");
    }

    private void parseRule() {

        consumir(TokenType.REGRA);
        consumir(TokenType.IDENTIFIER); // Ex: TESTE

        consumir(TokenType.NIVEL);
        consumir(TokenType.ALTA);       // Valida o token ALTA que estava sendo pulado

        consumir(TokenType.SE);
        consumir(TokenType.USER_ROLE);   // Valida a variável USER_ROLE
        consumir(TokenType.EQUALS);

        // Seu lexer identifica aspas e o conteúdo como IDENTIFIER:
        consumir(TokenType.IDENTIFIER); // Primeiro '"'
        consumir(TokenType.IDENTIFIER); // Valor 'ADMIN'
        consumir(TokenType.IDENTIFIER); // Segundo '"'

        consumir(TokenType.ACAO);
        consumir(TokenType.REJEITAR);   // Valida a ação REJEITAR

        consumir(TokenType.SEMICOLON);  // Valida o ';'
    }

    // ---------------- CORE ----------------

    private Token atual() {
        return tokens.get(current);
    }

    private void avancar() {
        if (!isAtEnd()) current++;
    }

    private boolean verificar(TokenType type) {
        return !isAtEnd() && atual().getType() == type;
    }

    private void consumir(TokenType type) {
        if (verificar(type)) {
            avancar();
        } else {
            throw new RuntimeException(
                "Esperado: " + type +
                " encontrado: " + atual().getType() +
                " (" + atual().getValue() + ")"
            );
        }
    }

    private boolean isAtEnd() {
        return atual().getType() == TokenType.EOF;
    }
}
