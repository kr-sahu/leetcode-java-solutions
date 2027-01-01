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