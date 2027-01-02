class Solution {
    public int secondHighest(String s) {
        char ch1 = '0';
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch >= '0' && ch <= '9') {
                if (ch > ch1) {
                    ch1 = ch;
                }
            }
        }
        char ch2 = '0';
        boolean found = false;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch >= '0' && ch <= '9') {
                if (ch < ch1 && (!found || ch > ch2)) {
                    ch2 = ch;
                    found = true;
                }
            }
        }

        return found ? ch2 - '0' : -1;
    }
}