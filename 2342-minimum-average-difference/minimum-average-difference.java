class Solution {
    public int minimumAverageDifference(int[] nums) {
        int hsum=0;
        long fsum=0;
        for(int i=0;i<nums.length;i++){
            fsum+=nums[i];
        }
        
        long sum=0;
        long min=Integer.MAX_VALUE;
        long ans=0;
        int result=0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            long savg=sum/(i+1);
            long havg=0;
             if(i!=nums.length-1){
                havg=(fsum-sum)/(nums.length-i-1);
            }
            ans=Math.abs(savg-havg);
            if(min>ans){
                min=ans;
                result=i;
            }
        }
    return result;

    }
}