package gr.hua.dit.compiler;

import gr.hua.dit.compiler.errors.LexicalException;
import gr.hua.dit.compiler.errors.SemanticException;
import gr.hua.dit.compiler.errors.SyntaxException;
import gr.hua.dit.compiler.utils.ArgumentParser;

import java.io.*;

/**
 * Compiler entry point
 * Initializes the argument parser and starts off the compilation pipeline
 */
public class Main {
    public static void main(String[] args) {
        ArgumentParser argParser = new ArgumentParser(args);
        try {
            Compiler compiler = new Compiler(argParser);
            compiler.compile();
            System.out.println("Compilation completed");
        } catch (FileNotFoundException e) {
            System.err.println("Error: File not found: " + argParser.getFileName());
            System.exit(1);
        } catch (LexicalException e) {
            System.err.println(e.getMessage());
            System.exit(1);
        } catch (SyntaxException e) {
            System.err.println(e.getMessage());
            System.exit(1);
        } catch (SemanticException e) {
            System.err.println("Semantic Error: " + e.getMessage());
            System.exit(1);
        } catch (IOException e) {
            System.err.println("IO Error: Failed to write .class file: " + e.getMessage());
            System.exit(1);
        } catch (Exception e) {
            System.err.println("Error during execution: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
    }
}
