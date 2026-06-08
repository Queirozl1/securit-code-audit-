package lexer;

import java.util.ArrayList;
import java.util.List;

public class Scanner {

    private final String source;

    public Scanner(String source) {
        this.source = source;
    }

    public List<Token> scan() {

        List<Token> tokens = new ArrayList<>();

        String[] palavras = source
                .replace(";", " ; ")
                .replace("\"", " \" ")
                .split("\\s+");

        int linha = 1;

        for (String palavra : palavras) {

            if (palavra.isBlank()) {
                continue;
            }

            TokenType tipo = identificarToken(palavra);

            tokens.add(
                    new Token(
                            tipo,
                            palavra,
                            linha,
                            1
                    )
            );
        }

        tokens.add(
                new Token(
                        TokenType.EOF,
                        "EOF",
                        linha,
                        1
                )
        );

        return tokens;
    }

    private TokenType identificarToken(String palavra) {

        switch (palavra) {

            case "AUDITORIA":
                return TokenType.AUDITORIA;

            case "DEFINIR":
                return TokenType.DEFINIR;

            case "EXECUTAR":
                return TokenType.EXECUTAR;

            case "FIM":
                return TokenType.FIM;

            case "REGRA":
                return TokenType.REGRA;

            case "NIVEL":
                return TokenType.NIVEL;

            case "SE":
                return TokenType.SE;

            case "ACAO":
                return TokenType.ACAO;

            case "BAIXA":
                return TokenType.BAIXA;

            case "MEDIA":
                return TokenType.MEDIA;

            case "ALTA":
                return TokenType.ALTA;

            case "CRITICA":
                return TokenType.CRITICA;

            case "AND":
                return TokenType.AND;

            case "OR":
                return TokenType.OR;

            case "CONTAINS":
                return TokenType.CONTAINS;

            case "EQUALS":
                return TokenType.EQUALS;

            case "MATCHES":
                return TokenType.MATCHES;

            case "NOT":
                return TokenType.NOT;

            case "REJEITAR":
                return TokenType.REJEITAR;

            case "NOTIFICAR":
                return TokenType.NOTIFICAR;

            case "SOLICITAR_MFA":
                return TokenType.SOLICITAR_MFA;

            case "LOG_ERROR":
                return TokenType.LOG_ERROR;

            case "TOKEN":
                return TokenType.TOKEN;

            case "SCOPE":
                return TokenType.SCOPE;

            case "USER_ROLE":
                return TokenType.USER_ROLE;

            case "FILE_TYPE":
                return TokenType.FILE_TYPE;

            case "PERMISSION":
                return TokenType.PERMISSION;

            case ";":
                return TokenType.SEMICOLON;

            default:
                return TokenType.IDENTIFIER;
        }
    }
}