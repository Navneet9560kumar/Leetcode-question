class Solution {
    public boolean validateStackSequences(int[] pushed, int[] popped) {

        int n = pushed.length;
        int m = popped.length;

        Stack<Integer> st = new Stack<>();

        int i = 0, j = 0;

        while (i < n) {

            st.push(pushed[i]);
            i++;

            while (!st.isEmpty() && j < m && popped[j] == st.peek()) {
                st.pop();
                j++;
            }
        }

        return j == m;
    }
}