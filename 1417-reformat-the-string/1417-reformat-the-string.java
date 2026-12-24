class Solution {
    public String reformat(String s) {
        Stack<Character> st1 = new Stack<>();
        Stack<Character> st2 = new Stack<>();
        for (char c : s.toCharArray()) {
            if (Character.isDigit(c))
                st1.push(c);
            else
                st2.push(c);
        }
        if (Math.abs(st1.size() - st2.size()) > 1)
            return "";
        StringBuilder sb = new StringBuilder();
        if (st2.size() > st1.size())
            sb.append(st2.pop());
        while (!st1.isEmpty() && !st2.isEmpty()) {
            sb.append(st1.pop());
            sb.append(st2.pop());
        }
        if (!st1.isEmpty())
            sb.append(st1.pop());
        return sb.toString();
    }
}