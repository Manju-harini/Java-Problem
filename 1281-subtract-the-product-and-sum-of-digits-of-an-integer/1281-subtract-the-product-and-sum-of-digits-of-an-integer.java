class Solution {
    public int subtractProductAndSum(int n) {
        int temp=n;
        int sum=0;
        int product=1;
        while(temp>0){
            int remain=temp%10;
            sum=sum+remain;
            temp=temp/10;

        }
        temp=n;
        while(temp>0){
            int remains=temp%10;
            product=product*remains;
            temp=temp/10;
        }
        int result=product-sum;
        return result;

    }
}