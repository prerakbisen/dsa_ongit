class Solution {
    public boolean isUgly(int n) {
        if(n<=0) return false;
        int[] p = {2,3,5};
        for(int a : p){
            while(n%a==0){
                n=n/a;
            }
        }
        return n==1;
    }
}