class Solution {
    public int[] shuffle(int[] nums, int n) {
        int mid=(0+nums.length)/2;
        int[] l=new int[mid];
        int[] r=new int[mid];
        for(int i=0;i<mid;i++)
        {
            l[i]=nums[i];
        }
        for(int j=0;j<mid;j++){
            r[j]=nums[mid+j];
        } 
        int len=nums.length;
        int[] res=new int[len];
        for(int i=0;i<n;i++){
            res[2*i]=l[i];
            res[2*i+1]=r[i];
        }
        return res;
    
    }
}