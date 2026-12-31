class Solution {
    public String simplifyPath(String path) {
        // .. double dot means fi we are inside the any directlry that means we are moving out of
        // the directry so pop the last element we simpley ignore . and "" because it do not make
        // any sence of . in file system remians inside folder. we will stay in the same folder so
        // ignore to push in stack

        Stack<String> stack = new Stack();
        String[] paths = path.split("/");
        for (String current : paths) {
            if (current.equals("..")) {
                if (!stack.isEmpty())
                    stack.pop();
            } else if (!current.equals("") && !current.equals(".")) {
                stack.push(current);
            }
        }

        return "/" + String.join("/", stack);
    }
}

//[, neetcode, practice, , ..., , , .., courses]
