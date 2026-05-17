package utils;
import java.io.*;
import java.util.*;

public class LowHIndexException extends Exception {
    private static final long serialVersionUID = 1L;

    public LowHIndexException() { super("Researcher's H-index is too low."); }
    public LowHIndexException(String message) { super(message); }
}
