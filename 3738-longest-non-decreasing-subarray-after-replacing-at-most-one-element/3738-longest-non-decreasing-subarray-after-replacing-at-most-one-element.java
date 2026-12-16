class Solution {
    public int longestSubarray(int[] nums) {
          int n = nums.length;
          int prevSUbarrayLen=0;
          int i=0;
          int res =1;

          while(i<n){
            int j=i;
            while(j+1<n && nums[j]<=nums[j+1])
            j++;
            int len = j-i+1;

            //case 1 
            res = Math.max(res,Math.min(len+1,n));
            //case 2 
            if(i>=2){
                boolean changeLeft = (nums[i-2]<=nums[i]);
                boolean changeCurr  = (i+1<n)&& (nums[i-1]<=nums[i+1]);

                if(changeLeft||changeCurr ){
                    res = Math.max(res,prevSUbarrayLen+len);
                }
            }
            prevSUbarrayLen =len;
            i = j+1;
          }
          return res;
    } 
}