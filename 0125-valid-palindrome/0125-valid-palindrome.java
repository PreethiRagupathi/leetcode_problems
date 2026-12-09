class Solution {
    public boolean isPalindrome(String s) {
        String str=s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        int n=str.length();
        char[] ch=new char[n];
        int j=0;
        for(int i=n-1;i>=0;i--){
            ch[j]=str.charAt(i);
            j++;
        }
        String reversed = new String(ch);
        return str.equals(reversed);
    }
}