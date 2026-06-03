package gr.hua.dit.compiler;

import java.io.*;
import java_cup.runtime.Symbol;
import gr.hua.dit.compiler.errors.LexicalException;

%%

%class Lexer
%public
%unicode
%line
%column
%cup
%xstate COMMENT

%eofval{
    return createSymbol(Symbols.EOF);
%eofval}

%{
    private StringBuffer sb = new StringBuffer();

    private Symbol createSymbol(int type) {
        return new Symbol(type, yyline+1, yycolumn+1);
    }

    private Symbol createSymbol(int type, Object value) {
        return new Symbol(type, yyline+1, yycolumn+1, value);
    }

    int c = 0; // comment counter
%}

// macros
delim =      [ \t\n\r]
ws    =      {delim}+
l     =      [A-Za-z]
d     =      [0-9]
id    =      {l}({l}|{d}|"_"|"?")*              // start with a leter and contain 0 or more letters or digits or underscores or the "?"
escSq =      \\[ntr0\\\'\"]|\\x[0-9a-fA-F]{2}   // start with a backslash followed by one of the following (n, t, r, 0, \, ', ") OR \x followed by 2 hex digits
%%

// symbolic operators
"+"             { return createSymbol(Symbols.T_plus);  }
"-"             { return createSymbol(Symbols.T_minus); }
"*"             { return createSymbol(Symbols.T_times); }
"/"             { return createSymbol(Symbols.T_div);   }
"#"             { return createSymbol(Symbols.T_pound); }
"="             { return createSymbol(Symbols.T_eq);    }
"<>"            { return createSymbol(Symbols.T_neq);   }
"<"             { return createSymbol(Symbols.T_lt);    }
">"             { return createSymbol(Symbols.T_gt);    }
"<="            { return createSymbol(Symbols.T_le);    }
">="            { return createSymbol(Symbols.T_ge);    }

// seperators
"("             { return createSymbol(Symbols.T_lpar);  }
")"             { return createSymbol(Symbols.T_rpar);  }
"["             { return createSymbol(Symbols.T_lbrac); }
"]"             { return createSymbol(Symbols.T_rbrac); }
","             { return createSymbol(Symbols.T_comma); }
";"             { return createSymbol(Symbols.T_semi);  }
":"             { return createSymbol(Symbols.T_colon); }
":="            { return createSymbol(Symbols.T_assign);}

// keywords
"and"           { return createSymbol(Symbols.T_and);   }
"bool"          { return createSymbol(Symbols.T_bool);  }
"char"          { return createSymbol(Symbols.T_char);  }
"decl"          { return createSymbol(Symbols.T_decl);  }
"def"           { return createSymbol(Symbols.T_def);   }
"else"          { return createSymbol(Symbols.T_else);  }
"elsif"         { return createSymbol(Symbols.T_elsif); }
"end"           { return createSymbol(Symbols.T_end);   }
"exit"          { return createSymbol(Symbols.T_exit);  }
"false"         { return createSymbol(Symbols.T_false); }
"for"           { return createSymbol(Symbols.T_for);   }
"head"          { return createSymbol(Symbols.T_head);  }
"if"            { return createSymbol(Symbols.T_if);    }
"int"           { return createSymbol(Symbols.T_int);   }
"list"          { return createSymbol(Symbols.T_list);  }
"mod"           { return createSymbol(Symbols.T_mod);   }
"new"           { return createSymbol(Symbols.T_new);   }
"nil"           { return createSymbol(Symbols.T_nil);   }
"nil?"          { return createSymbol(Symbols.T_nilq);  }
"not"           { return createSymbol(Symbols.T_not);   }
"or"            { return createSymbol(Symbols.T_or);    }
"ref"           { return createSymbol(Symbols.T_ref);   }
"return"        { return createSymbol(Symbols.T_return);}
"skip"          { return createSymbol(Symbols.T_skip);  }
"tail"          { return createSymbol(Symbols.T_tail);  }
"true"          { return createSymbol(Symbols.T_true);  }


{d}+            {
                    try { return createSymbol(Symbols.T_num, Integer.valueOf(yytext())); } 
                    catch (NumberFormatException e) {
                            throw new RuntimeException("Error: Integer out of bounds at line " + (yyline+1) + ": " + yytext());
                    }
                }

{id}            { return createSymbol(Symbols.T_id, yytext());}

// white space
{ws}            {}
// single line comment
"%".*           {}

<YYINITIAL> "<*" { yybegin(COMMENT); c = 1; }
<COMMENT> "<*"   { c++; }
<COMMENT> "*>"   {
                    c--;
                    if (c == 0) {
                        yybegin(YYINITIAL);
                    }
                 }
<COMMENT> [^]    {}
<COMMENT> <<EOF>> { System.err.println("Error: Unclosed comment at end of file"); System.exit(1); }

\'([^\'\\\n\r]|{escSq})\'  { 
    String text = yytext();
    String inner = text.substring(1, text.length() - 1);
    char c;
    
    if (inner.length() == 1) {
        c = inner.charAt(0);
    } else {
        // escape sequences
        switch (inner.charAt(1)) {
            case 'n':  c = '\n'; break;
            case 't':  c = '\t'; break;
            case 'r':  c = '\r'; break;
            case '0':  c = '\0'; break;
            case '\\': c = '\\'; break;
            case '\'': c = '\''; break;
            case '"':  c = '\"'; break;
            case 'x':  // hex \xnn
                c = (char) Integer.parseInt(inner.substring(2), 16);
                break;
            default:   c = inner.charAt(1);
        }
    }
    // return a Character object to the parser
    return createSymbol(Symbols.T_char_const, Character.valueOf(c));
}
\"([^\"\n\r\\]|{escSq})*\" { return createSymbol(Symbols.T_string_const, yytext()); }

[^]   {
        throw new LexicalException("Illegal character '" + yytext() + "'", yyline + 1, yycolumn + 1);
      }
