class Solution {
    public String removeDuplicates(String s) {
       int n = s.length();
       Stack<Character> st = new Stack<>();
        for(int i=0; i<n;i++){
                 char ch = s.charAt(i);
          if (!st.isEmpty() && st.peek() == ch){
                st.pop();
            }else{
                st.push(ch);
            }
        }
   Stack<Character> gt = new Stack<>();
     while (!st.isEmpty()) {
            gt.push(st.pop());
        }
        String result = "";

        while (!gt.isEmpty()) {
            result += gt.pop();
        }
        return result;
    }
}