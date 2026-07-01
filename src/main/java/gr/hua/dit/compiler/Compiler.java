package gr.hua.dit.compiler;

import gr.hua.dit.compiler.ast.Program;
import gr.hua.dit.compiler.symbols.SymbolTable;
import gr.hua.dit.compiler.utils.ASTPrinter;
import gr.hua.dit.compiler.utils.ArgumentParser;
import gr.hua.dit.compiler.utils.SymbolTablePrinter;
import gr.hua.dit.compiler.utils.TokenPrinter;
import gr.hua.dit.compiler.visitors.JavaASMGenerator;
import gr.hua.dit.compiler.visitors.ScopeChecker;
import gr.hua.dit.compiler.visitors.TypeChecker;
import java_cup.runtime.Symbol;

import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.InputStream;
import java.io.Reader;
import java.util.jar.Attributes;
import java.util.jar.JarEntry;
import java.util.jar.JarOutputStream;
import java.util.jar.Manifest;

/**
 * This class hosts the compilation process
 *      It reads the tony file and generates tokens,
 *      from the tokens it builds the AST
 *      Does Semantic Analysis on the AST ( Scope Building, Type Checking )
 */
public class Compiler {
    private ArgumentParser args;
    private SymbolTable globalSymbolTable;

    public Compiler(ArgumentParser args) {
        this.args = args;
        this.globalSymbolTable = new SymbolTable();
    }

    public void compile() throws Exception {
        Program program = parseFile();
        if (program == null) return; // if -printTokens is selected stop here
        analyzeSemantics(program);
        generateCode(program);
    }

    /**
     * Performs lexical and syntax analysis on the input file
     * Generates tokens and builds the AST
     * @return The root of the AST, or null if -printTokens flag was given
     * @throws Exception If a parser errors cccurs
     */
    private Program parseFile() throws Exception {
        Reader reader = new FileReader(args.getFileName());
        Lexer lexer = new Lexer(reader);

        if (args.isPrintTokens()) {
            TokenPrinter.printTokens(lexer);
            return null;
        }

        System.out.println("Compiling file: " + args.getFileName());
        Parser parser = new Parser(lexer);
        Symbol result = parser.parse();
        Program program = (Program) result.value;

        if (args.isPrintAST()) ASTPrinter.print(program);
        return program;
    }

    /**
     * Does semantic analysis on the AST
     * @param program The program node of the ast
     * @throws Exception If a semantic error occurs
     */
    private void analyzeSemantics(Program program) throws Exception {
        globalSymbolTable.setPrintSymbols(args.isPrintSymbols());

        System.out.println("Semantic Analysis: Scope Checking");
        program.accept(new ScopeChecker(globalSymbolTable));

        System.out.println("Semantic Analysis: Type Checking");
        program.accept(new TypeChecker(globalSymbolTable));

        if (args.isPrintSymbols()) {
            System.out.println("--- GLOBAL SYMBOL TABLE ---");
            SymbolTablePrinter.print(globalSymbolTable);
        }
    }

    /**
     * Translates the AST into JVM bytecode and writes the .class file
     * @param program The root node of the AST
     * @throws Exception If an ASM or IO error occurs
     */
    private void generateCode(Program program) throws Exception {
        System.out.println("Code Generation: Generating JVM Bytecode");

        File sourceFile = new File(args.getFileName());
        String className = sourceFile.getName();
        if (className.lastIndexOf('.') > 0) className = className.substring(0, className.lastIndexOf('.'));
        className = className.substring(0, 1).toUpperCase() + className.substring(1); // cap first letter
        JavaASMGenerator gen = new JavaASMGenerator(className, globalSymbolTable);
        program.accept(gen);

        if (args.isBuildJar()) {
            buildExecutableJar(className, gen.getBytecode());
        } else {
            String outputFileName = className + ".class";
            gen.writeClass(outputFileName);
            System.out.println("Successfully generated: " + outputFileName);
        }
    }

    /**
     * Bundles the user's compiled code AND the Tony Standard Library into one executable JAR
     */
    private void buildExecutableJar(String className, byte[] bytecode) throws Exception {
        String jarName = className + ".jar";

        Manifest manifest = new Manifest();
        manifest.getMainAttributes().put(Attributes.Name.MANIFEST_VERSION, "1.0");
        manifest.getMainAttributes().put(Attributes.Name.MAIN_CLASS, className);

        try (JarOutputStream jos = new JarOutputStream(new FileOutputStream(jarName), manifest)) {
            // write the compiled user class
            jos.putNextEntry(new JarEntry(className + ".class"));
            jos.write(bytecode);
            jos.closeEntry();

            byte[] buffer = new byte[1024];
            int bytesRead;

            // bundle the Tony Standard Library
            String stdLibPath = "gr/hua/dit/compiler/runtime/TonyStdLib.class";
            InputStream stdLibStream = getClass().getClassLoader().getResourceAsStream(stdLibPath);
            if (stdLibStream == null) {
                throw new Exception("Compiler Error: Could not locate TonyStdLib.class to bundle!");
            }
            jos.putNextEntry(new JarEntry(stdLibPath));
            while ((bytesRead = stdLibStream.read(buffer)) != -1) {
                jos.write(buffer, 0, bytesRead);
            }
            jos.closeEntry();

            // bundle the TonyListNode inner class
            String listNodePath = "gr/hua/dit/compiler/runtime/TonyStdLib$TonyListNode.class";
            InputStream listNodeStream = getClass().getClassLoader().getResourceAsStream(listNodePath);
            if (listNodeStream != null) {
                jos.putNextEntry(new JarEntry(listNodePath));
                while ((bytesRead = listNodeStream.read(buffer)) != -1) {
                    jos.write(buffer, 0, bytesRead);
                }
                jos.closeEntry();
            }

            // bundle the Tony Activation Record Frame
            String framePath = "gr/hua/dit/compiler/runtime/TonyFrame.class";
            InputStream frameStream = getClass().getClassLoader().getResourceAsStream(framePath);
            if (frameStream == null) {
                throw new Exception("Compiler Error: Could not locate TonyFrame.class to bundle!");
            }
            jos.putNextEntry(new JarEntry(framePath));
            while ((bytesRead = frameStream.read(buffer)) != -1) {
                jos.write(buffer, 0, bytesRead);
            }
            jos.closeEntry();
        }
        System.out.println("Successfully generated Executable JAR: " + jarName);
    }
}
