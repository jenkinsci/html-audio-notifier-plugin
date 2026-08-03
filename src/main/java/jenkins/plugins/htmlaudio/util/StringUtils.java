package jenkins.plugins.htmlaudio.util;


/**
 * Collection of string-related utils.
 * 
 * @author Lars Hvile
 */
public final class StringUtils {
    
    /**
     * Returns {@code null} if a provided string is empty.
     * A string is considered empty when it is null or contains only whitespace.
     */
    public static String nullIfEmpty(String str) {
        return (str == null || str.trim().length() == 0)
            ? null
            : str;
    }
    
    
    private StringUtils() {
    }
}
