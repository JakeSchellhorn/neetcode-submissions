class Solution {
    public boolean isValid(String s) {
        if (s.length() < 2) return false;
        List<String> open = Arrays.asList("(", "{", "[");
        List<String> closed = Arrays.asList(")", "}", "]");
        if (closed.contains(s.substring(0,1))) return false;
        Stack<String> openStack = new Stack<>();
        List<String> chars = Arrays.asList(s.split(""));
        for (String c : chars) {
            if (open.contains(c)) {
                openStack.push(c);
                continue;
            } else {
                if (openStack.isEmpty()) return false;
                int openIndex = open.indexOf(openStack.peek());
                if (!(c.equals(closed.get(openIndex)))) {
                    return false;
                }
                openStack.pop();
            }
        }
        return openStack.isEmpty();
    }
}
