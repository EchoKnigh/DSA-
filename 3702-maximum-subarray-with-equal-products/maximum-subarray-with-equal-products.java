class Solution {
    public int maxLength(int[] nums) {
        int n= nums.length;
        int maxlen=0;
        for(int i=0;i<n;i++){
            long product=1;
            int g=0;
            long l=1;

            for(int j=i;j<n;j++){
                product*=nums[j];

                g=gcd(g,nums[j]);
                l=(l/gcd((int)l,nums[j]))*nums[j];

                if(product==(long)g*l){
                    maxlen=Math.max(maxlen,j-i+1);
                }
            }
        }
        return maxlen;
    }
    public int gcd(int a, int b){
        while(b!=0){
            int temp=b;
            b=a%b;
            a=temp;
        }
        return a;
    }
    public int lcm(int a,int b){
        return (a/gcd(a,b)*b);
    }
}