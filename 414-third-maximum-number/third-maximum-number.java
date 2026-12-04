class Solution {
    public int thirdMax(int[] nums) {
        long v1 = Long.MIN_VALUE;
        long v2 = Long.MIN_VALUE;
        long v3 = Long.MIN_VALUE;

        for(int num :nums){
            if(num==v1||num==v2||num==v3){
                continue;
            }
            if(num>v1){
                v3=v2;
                v2=v1;
                v1=num;
            }
            else if(num>v2){
                v3=v2;
                v2=num;
            }
            else if(num>v3){
                v3=num;
            }
        } 
        return v3==Long.MIN_VALUE?(int)v1:(int)v3;
    }
}