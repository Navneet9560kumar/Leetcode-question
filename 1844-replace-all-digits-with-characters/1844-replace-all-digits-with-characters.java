class Solution {
    public String replaceDigits(String s) {
        int n= s.length();
        char[]arr = s.toCharArray();
        for(int i=1;i<n;i+=2){
            char shiftedCh = (char)(arr[i-1]+ (arr[i]-'0'));
            arr[i] = shiftedCh;

        }
        return new String(arr);
    }
}