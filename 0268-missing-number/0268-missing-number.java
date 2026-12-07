class Solution {
    public int missingNumber(int[] nums) {
        int n=nums.length;
        int sum=n*(n+1)/2;
        int current=0;
        for(int i=0;i<n;i++){
            current=current+nums[i];
        }
        return sum-current;
    }
}