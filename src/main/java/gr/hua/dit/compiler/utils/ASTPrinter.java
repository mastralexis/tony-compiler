package gr.hua.dit.compiler.utils;

import gr.hua.dit.compiler.ast.ASTNode;

public class ASTPrinter {
    public static void print(ASTNode node) {
        System.out.println("===== Printing AST =====");
        if (node != null) node.print("");
        else System.out.println("Failed to print AST");
    }
}