package gr.hua.dit.compiler.utils;

import gr.hua.dit.compiler.ast.ASTNode;

/**
 * Utility class for printing the Abstract Syntax Tree
 * to the terminal for visualization
 */
public class ASTPrinter {
    /**
     * Starts the printing of the AST from the root node
     * @param node the given root node
     */
    public static void print(ASTNode node) {
        System.out.println("===== Printing AST =====");
        if (node != null) node.print("");
        else System.out.println("Failed to print AST");
    }
}