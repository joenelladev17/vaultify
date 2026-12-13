
import javax.swing.text.*;

public class NumberOnlyFilter extends DocumentFilter {

    private final boolean allowDecimal;

    public NumberOnlyFilter() {
        this(false);
    }

    public NumberOnlyFilter(boolean allowDecimal) {
        this.allowDecimal = allowDecimal;
    }

    @Override
    public void insertString(FilterBypass fb, int offset,
                             String text, AttributeSet attr)
            throws BadLocationException {

        replace(fb, offset, 0, text, attr);
    }

    @Override
    public void replace(FilterBypass fb, int offset, int length,
                        String text, AttributeSet attr)
            throws BadLocationException {

        String current = fb.getDocument().getText(
                0, fb.getDocument().getLength()
        );

        String updated = current.substring(0, offset)
                + (text == null ? "" : text)
                + current.substring(offset + length);

        boolean valid;

        if (allowDecimal) {
            valid = updated.matches("\\d*(\\.\\d*)?");
        } else {
            valid = updated.matches("\\d*");
        }

        if (valid) {
            fb.replace(offset, length, text, attr);
        }
    }
}

