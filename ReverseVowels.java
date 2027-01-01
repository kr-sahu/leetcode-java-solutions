class Solution {
    public String reverseVowels(String s) {
        String str = s.toLowerCase();
        char[] c = s.toCharArray();
        int n = s.length() - 1;
        int i = 0; char temp = '\0';
        while (i < n) {
            if (str.charAt(i) == 'a' || str.charAt(i) == 'e' || str.charAt(i) == 'i' || str.charAt(i) == 'o' || str.charAt(i) == 'u') {
                if (temp == '\0' || (temp == s.charAt(i) && s.charAt(i) != s.charAt(n)))
                    temp = s.charAt(i);
                else {
                    c[n] = c[i];
                    c[i] = temp;
                    temp = '\0';
                    i++; n--;
                }
            }
            else i++;
            if (str.charAt(n) == 'a' || str.charAt(n) == 'e' || str.charAt(n) == 'i' || str.charAt(n) == 'o' || str.charAt(n) == 'u') {
                if (temp == '\0'|| (temp == s.charAt(n) && s.charAt(i) != s.charAt(n)))
                    temp = s.charAt(n);
                else {
                    c[i] = c[n];
                    c[n] = temp;
                    temp = '\0';
                    n--; i++;
                }
            }
            else n--;
        }
        s = new String(c);
        return s;
    }
}

/*class Solution {
    public String reverseVowels(String s) {
        char[] c = s.toCharArray();
        int n = s.length() - 1;
        int i = 0, flag1 = 0, flag2 = 0;
        char temp = '\0';
        while (i < n) {
            if (s.charAt(i) == 'a' || s.charAt(i) == 'e' || s.charAt(i) == 'i' || s.charAt(i) == 'o' || s.charAt(i) == 'u' || s.charAt(i) == 'A' || s.charAt(i) == 'E' || s.charAt(i) == 'I' || s.charAt(i) == 'O' || s.charAt(i) == 'U')
                flag1 = 1;
            else i++;
            if (s.charAt(n) == 'a' || s.charAt(n) == 'e' || s.charAt(n) == 'i' || s.charAt(n) == 'o' || s.charAt(n) == 'u' || s.charAt(n) == 'A' || s.charAt(n) == 'E' || s.charAt(n) == 'I' || s.charAt(n) == 'O' || s.charAt(n) == 'U')
                flag2 = 1;
            else n--;
            if (flag1 == 1 && flag2 == 1){
                temp = c[i];
                c[i] = c[n];
                c[n] = temp;
                n--; i++;
                flag1 = 0; flag2 = 0;
            }
        }
        s = new String(c);
        return s;
    }
}*/