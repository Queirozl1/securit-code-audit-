import java.io.PrintStream;
import java.util.List;
import java.util.Objects;
import lexer.Scanner;
import parser.Parser;

public class Main {
   public Main() {
   }

   public static void main(String[] var0) {
      String var1 = "AUDITORIA TESTE\nDEFINIR\nREGRA ADMIN\nNIVEL ALTA\nSE USER_ROLE EQUALS \"ADMIN\"\nACAO REJEITAR;\nEXECUTAR\nFIM\n";
      Scanner var2 = new Scanner(var1);
      List var3 = var2.scan();
      PrintStream var10001 = System.out;
      Objects.requireNonNull(var10001);
      var3.forEach(var10001::println);
      Parser var4 = new Parser(var3);
      var4.parse();
   }
}
