class Solution {
    public boolean canMakeSubsequence(String s, String t) {
int n=s.length();
        int m=t.length();
        if(n>m){
            return false;
        }
        int a=0;
        int b=0;
        for(int i=0;i<m&& b<n;i++){
            if(b<n && s.charAt(b)==t.charAt(i)){
                b++;
            }
            b=Math.max(b,a+1);
            if(a<n && s.charAt(a)==t.charAt(i)){
                a++;
            }
        }
        return b==n;
    }
}