package gr.hua.dit.compiler.runtime;

/**
 * Used as an Activation Record for a function that works with the JVM
 */
public class TonyFrame {
    public TonyFrame staticLink; // outer function's activation record
    public int[] locals;         // array holding all the locals variables for this function

    /**
     * constructor
     * @param staticLink The parent frame
     * @param numLocals The number of local variables of the function
     */
    public TonyFrame(TonyFrame staticLink, int numLocals) {
        this.staticLink = staticLink;
        this.locals = new int[numLocals];
    }
}
