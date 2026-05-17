package utils;



import java.io.*;
import java.util.*;

public class Exception extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public Exception() { super(); }
    public Exception(String message) { super(message); }
}
