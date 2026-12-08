class Solution {
    public String decodeString(String s) {

        Deque<Integer> countStack = new ArrayDeque<>();
        Deque<StringBuilder> stringStack = new ArrayDeque<>();

        int number = 0;
        StringBuilder curr = new StringBuilder();

        for(char ch : s.toCharArray()) {

            // Case 1: Digit
            if(Character.isDigit(ch)) {
                number = number * 10 + (ch - '0');
            }

            // Case 2: Opening bracket
            else if(ch == '[') {

                countStack.push(number);
                stringStack.push(curr);

                number = 0;
                curr = new StringBuilder();
            }

            // Case 3: Closing bracket
            else if(ch == ']') {

                int repeatCount = countStack.pop();

                StringBuilder prev = stringStack.pop();

                for(int i = 0; i < repeatCount; i++) {
                    prev.append(curr);
                }

                curr = prev;
            }

            // Case 4: Character
            else {
                curr.append(ch);
            }
        }

        return curr.toString();
    }
}