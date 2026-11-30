class Solution {
    public boolean checkPerfectNumber(int n) {
        int  sum_num=0;
        for(int i=1; i<n ; i++){
            if(n %i==0){
                sum_num+=i;
            }
        }
        if(sum_num== n){
            return true;
        }
        else {
            return false;
        }
    }
}