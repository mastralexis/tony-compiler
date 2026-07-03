package gr.hua.dit.compiler.runtime;

import java.util.Scanner;

/**
 * The Standard library for the Tony lang
 * This class provides the Java implementation for all
 * builtin tony functions
 */
public class TonyStdLib {

    private static final Scanner sc = new Scanner(System.in);

    /**
     * Printing functions
     */
    public static void puti(int n)     { System.out.print(n); }
    public static void putb(boolean b) { System.out.print(b); }
    public static void putc(char c)    { System.out.print(c); }
    public static void puts(char[] s) {
        if (s == null) return;
        for (char c : s) {
            if (c == '\0') break;
            System.out.print(c);
        }
    }

    /**
     * Input Functions
     */
    public static int geti() {
        while (!sc.hasNextInt()) sc.next();
        return sc.nextInt();
    }
    public static boolean getb() {
        while (!sc.hasNextBoolean()) sc.next();
        return sc.nextBoolean();
    }
    public static char getc() {
        return sc.next().charAt(0);
    }

    public static void gets(int n, char[] s) {
        if (s == null || n <= 0) return;
        String input = sc.next();
        int lengthToCopy = Math.min(input.length(), Math.min(n, s.length - 1));
        for (int i = 0; i < lengthToCopy; i++) s[i] = input.charAt(i);
        s[lengthToCopy] = '\0';
    }

    public static int abs(int n)  { return Math.abs(n); }
    public static int ord(char c) { return (int) c; }
    public static char chr(int n) { return (char) n;}

    public static int strlen(char[] s) {
        if (s == null) return 0;
        int len;
        for (len = 0; len < s.length && s[len] != '\0'; len++);
        return len;
    }

    public static int strcmp(char[] s1, char[] s2) {
        int i;
        for (i = 0; i < s1.length && i < s2.length && s1[i] != '\0' && s2[i] != '\0'; i++) {
            if (s1[i] != s2[i]) {
                return s1[i] - s2[i];
            }
        }
        int char1 = (i < s1.length) ? s1[i] : '\0';
        int char2 = (i < s2.length) ? s2[i] : '\0';
        return char1 - char2;
    }

    public static void strcpy(char[] trg, char[] src) {
        if (trg == null || src == null) return;
        int i;
        for (i = 0; i < src.length && i < trg.length - 1 && src[i] != '\0'; i++) {
            trg[i] = src[i];
        }
        if (i < trg.length) trg[i] = '\0';
    }

    public static void strcat(char[] trg, char[] src) {
        if (trg == null || src == null) return;
        int destLen = strlen(trg);
        int i;
        for (i = 0; i < src.length && destLen + i < trg.length - 1 && src[i] != '\0'; i++) {
            trg[destLen + i] = src[i];
        }
        if (destLen + i < trg.length) trg[destLen + i] = '\0';
    }

    /**
     * Represents a single node in a Tony list
     */
    public static class TonyListNode {
        public Object head; // the value stored at the head of the current list node
        public Object tail; // a reference pointing to the rest of the list
        public TonyListNode(Object head, Object tail) {
            this.head = head;
            this.tail = tail;
        }
    }

    public static Object cons(Object element, Object list) {
        return new TonyListNode(element, list);
    }

    public static boolean isNil(Object list) {
        return list == null;
    }

    public static Object head(Object list) {
        if (list == null) throw new RuntimeException("Empty list error");
        return ((TonyListNode) list).head;
    }

    public static Object tail(Object list) {
        if (list == null) throw new RuntimeException("Empty list error");
        return ((TonyListNode) list).tail;
    }
}
