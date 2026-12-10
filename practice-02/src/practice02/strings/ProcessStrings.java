package practice02.strings;

public class ProcessStrings implements StringOperations {
    @Override
    public int count(String text) {
        return text.codePointCount(0, text.length());
    }

    @Override
    public String oddPositions(String text) {
        int[] symbols = text.codePoints().toArray();
        StringBuilder result = new StringBuilder();
        for (int position = 0; position < symbols.length; position += 2) {
            result.appendCodePoint(symbols[position]);
        }
        return result.toString();
    }

    @Override
    public String reverse(String text) {
        return new StringBuilder(text).reverse().toString();
    }
}
