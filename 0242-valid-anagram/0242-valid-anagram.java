import java.util.Arrays;
class Solution {
    public boolean isAnagram(String s, String t) {
        int l1 = s.length();
        int l2 = t.length();
        if (l1 != l2) {
            return false;
        }
        char[] str1 = new char[l1];
        char[] str2 = new char[l2];
        for (int i = 0; i < l1; i++) {
            str1[i] = s.charAt(i);
        }
        for (int j = 0; j < l2; j++) {
            str2[j] = t.charAt(j);
        }
        Arrays.sort(str1);
        Arrays.sort(str2);
        int k = 0;
        while (k < l1) {
            if (str1[k] == str2[k]) {
                k++;
            } else {
                return false;
            }
        }
        return true;
    }
}
