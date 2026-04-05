package gr.hua.dit.compiler.utils;

import gr.hua.dit.compiler.Lexer;
import gr.hua.dit.compiler.Symbols;
import java.io.Reader;
import java_cup.runtime.Symbol;

public class TestLexer {

    public static void printTokens(Lexer lexer) throws Exception {
        System.out.println("====== Printing Tokens ======");

        Symbol s = lexer.next_token();
        while (s.sym != Symbols.EOF) {
            String tokenName = Symbols.terminalNames[s.sym];
            String value = (s.value != null) ? " | Value: " + s.value : "";

            System.out.println("Token: " + tokenName + value);
            s = lexer.next_token();
        }
    }
}
