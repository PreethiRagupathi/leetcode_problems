class Solution {
    public boolean isPalindrome(int x) {
        int reverse=0;
        int org=x;
        if(x<0){
            return false;
        }
        while(x>0){
            int n=x%10;
            reverse=reverse*10+n;
            x=x/10;
        }
        return reverse==org;
    }
}