class Solution {
    public boolean canAliceWin(int n) {
        int remove=10;
        boolean alicet=true;
        while(remove>0 && n>=remove){
            n=n-remove;
            alicet=!alicet;
            remove--;
        }
        return !alicet;
    }
}