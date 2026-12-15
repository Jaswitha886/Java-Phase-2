// Brute force approach

class Solution {
    public boolean isValid(String s) {
      StringBuilder sb=new StringBuilder(s);
      while(true){
        int oldlength=sb.length();
        for(int i=0;i<sb.length()-1;i++){
            if((sb.charAt(i)=='(' && sb.charAt(i+1)==')')||
            (sb.charAt(i)=='{' && sb.charAt(i+1)=='}')||
            (sb.charAt(i)=='[' && sb.charAt(i+1)==']')){
                sb.delete(i,i+2);
                break;
            }
        }
        if(sb.length()==oldlength){
            break;
        }
      }
      return sb.length()==0;
    }
}

//Optimal Approach

class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        for (char ch : s.toCharArray()) {
            if (ch == '(' || ch == '[' || ch == '{') {
                stack.push(ch);
            } else {
                if (stack.isEmpty()) {
                    return false;
                }
                char top = stack.pop();
                if (ch == ')' && top != '(') {
                    return false;
                }
                if (ch == ']' && top != '[') {
                    return false;
                }
                if (ch == '}' && top != '{') {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
}
