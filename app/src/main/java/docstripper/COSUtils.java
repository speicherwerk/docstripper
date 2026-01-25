package docstripper;

import java.util.stream.Collectors;

import org.apache.pdfbox.cos.*;

/**
 * Utility functions for working with {@link COSBase}.
 */
public class COSUtils {
    /**
     * Returns an "FYI" String of the object.
     * @param o the COSBase to generate an "FYI" string from
     * @return a "FYI" string representation of the given COSBase
     */
    public static String getFYI(COSBase o) {
        return switch (o) {
            case COSString s -> s.getString();
            case COSName name -> name.getName();
            case COSNumber n -> String.valueOf(n.longValue());
            case COSDictionary dict ->
                dict
                .entrySet()
                .stream()
                .map(e -> e.getKey().getName() + ": " + getFYI(e.getValue()))
                .collect(Collectors.joining("\n"));
            default -> o.toString();
        };
    }
}

