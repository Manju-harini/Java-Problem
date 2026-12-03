class Solution {
    public int[] getConcatenation(int[] nums) {
        int n=nums.length;
       int copy[]=new int[n];
       int c[]=new int[2*n];
       for(int i=0;i<n;i++){
        copy[i]=nums[i];
       }
       for(int i=0;i<n;i++){
        c[i]=nums[i];
       }
       for(int i=0;i<n;i++){
        c[i+n]=copy[i];
       
    }
        return c;
       

    }
}