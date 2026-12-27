class Solution {
    public int evalRPN(String[] arr) {

        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < arr.length; i++) {

            String s = arr[i];

            if (!s.equals("+") && !s.equals("-") &&
                !s.equals("*") && !s.equals("/")) {

                st.push(Integer.parseInt(s));

            } else {

                int v2 = st.pop();
                int v1 = st.pop();

                if (s.equals("+")) {
                    st.push(v1 + v2);
                }
                else if (s.equals("-")) {
                    st.push(v1 - v2);
                }
                else if (s.equals("*")) {
                    st.push(v1 * v2);
                }
                else if (s.equals("/")) {
                    st.push(v1 / v2);
                }
            }
        }

        return st.peek();
    }
}