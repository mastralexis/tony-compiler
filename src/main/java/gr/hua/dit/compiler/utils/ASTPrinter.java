package gr.hua.dit.compiler.utils;

import gr.hua.dit.compiler.ast.ASTNode;
import gr.hua.dit.compiler.visitors.ASTPrintVisitor;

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
        System.out.println("\n\n======== Printing AST ========");
        if (node != null) {
            try {
                node.accept(new ASTPrintVisitor());
            } catch (Exception e) {
                System.err.println("Error printing AST: " + e.getMessage());
            }
        }
        else System.out.println("Failed to print AST");
        System.out.println("=============================== \n\n");
    }
}
