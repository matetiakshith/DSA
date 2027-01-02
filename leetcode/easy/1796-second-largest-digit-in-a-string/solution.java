class Solution {
    public int secondHighest(String s) {
        char ch1='0';
        int k=0;
        for(int i=0;i<s.length();i++){
            if(ch1 < s.charAt(i)){
                if(s.charAt(i)>= '0' && s.charAt(i)<= '9'){
                    ch1=s.charAt(i);
                    k=i;
                }
            }
        }
        char ch2='0';
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch >= '0' && ch <= '9') {
                if (ch < ch1 && ch > ch2) {
                    ch2 = ch;
                }
            }
        }

        if (ch2 == '0') {
            return -1;
        }

        return ch2 - '0';
        }
    }
