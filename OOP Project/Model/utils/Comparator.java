package utils;

import java.io.*;
import java.util.*;

/**
 * 
 */
import java.io.Serializable;

public interface Comparator extends Serializable {
    int compare(Object o1, Object o2);
}
