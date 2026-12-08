class Solution {
    public int maximumWealth(int[][] accounts) {
        int n=accounts.length;
        int[] res=new int[n];
        for(int i=0;i<n;i++){
            int wealth=0;
            for(int j=0;j<accounts[i].length;j++){
                wealth+=accounts[i][j];
            }
            res[i]=wealth;
        }
        int max=res[0];
        for(int i=1;i<res.length;i++){
            if(res[i]>max){
                max=res[i];
            }
        }
        return max;
    }
}