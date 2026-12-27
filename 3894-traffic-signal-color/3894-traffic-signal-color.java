class Solution {
    public String trafficSignal(int arr) {
       
         if(arr==0){
             return "Green";
         }else if(arr==30) return "Orange";
         else if(arr>30 && arr<=90){
             return "Red";
         }else{
             return "Invalid";
         }
    }
}