class Solution {
    public int[] numberOfLines(int[] widths, String s) {
        int lines=1;
        int width=0;
        for(int i=0;i<s.length();i++)
        {
           int charWidth = widths[s.charAt(i) - 'a'];

            if (width + charWidth > 100) {
                lines++;
                width = charWidth;
            } else {
                width += charWidth;
            }
        }

        return new int[]{lines, width};
    }
}
    