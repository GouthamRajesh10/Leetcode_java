class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        int length = s.length();
        char[] arr = new char[length];
        arr = s.toCharArray();
        boolean status = true;
        boolean check = true;
        for (int i = 0; i < length; i++) {
            switch (arr[i]) {
                case '(':
                    stack.push(arr[i]);
                    break;
                case '[':
                    stack.push(arr[i]);
                    break;
                case '{':
                    stack.push(arr[i]);
                    break;
                case ')':
                    if (check != stack.isEmpty()) {
                        if ('(' == stack.peek()) {
                            stack.pop();
                        } else {
                            status = false;
                        }
                    } else {
                        i = 10;
                        status = false;
                    }
                    break;
                case '}':
                    if (check != stack.isEmpty()) {
                        if ('{' == stack.peek()) {
                            stack.pop();
                        } else {
                            status = false;
                        }

                    } else {
                        i = 10;
                        status = false;
                    }
                    break;
                case ']':
                    if (check != stack.isEmpty()) {
                        if ('[' == stack.peek()) {
                            stack.pop();
                        } else {
                            status = false;
                        }
                    } else {
                        i = 10;
                        status = false;
                    }
                    break;
            }
            if (status == false) {
                break;
            }
        }
        if (status == false || check != stack.isEmpty()) {
            return false;
        } else {
            return true;
        }

    }
}