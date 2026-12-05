class Solution {
    public boolean isValid(String s) {
        int n = s.length();
        Stack<Character> st = new Stack<>();
        for(char c : s.toCharArray()){
            if(c == '(' || c == '{' || c == '[') {
                st.push(c);
                continue;
            }
            if(st.isEmpty()) return false;
            char topBracket = st.peek();
            if(c == ')' && topBracket != '(') return false;
            if(c == '}' && topBracket != '{') return false;
            if(c == ']' && topBracket != '[') return false;
            st.pop();
        }
        return st.isEmpty();
    }
}