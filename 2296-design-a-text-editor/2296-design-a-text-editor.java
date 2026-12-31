class TextEditor {
    Stack<Character> s;
    Stack<Character> s2;

    public TextEditor() {
        this.s = new Stack<>();
        this.s2 = new Stack<>();
    }

    public void addText(String text) {
        for (int i = 0; i < text.length(); i++) {
            s.push(text.charAt(i));
        }
    }

    public int deleteText(int k) {
        int deleted = Math.min(k, s.size());
        for (int i = 0; i < deleted; i++) {
            s.pop();
        }
        return deleted;
    }

    private String getLastTen() {
        int len = Math.min(10, s.size());
        StringBuilder sb = new StringBuilder();

        for (int i = s.size() - len; i < s.size(); i++) {
            sb.append(s.get(i));
        }

        return sb.toString();
    }

    public String cursorLeft(int k) {
        int len=Math.min(k,s.size());
        for (int i = 0; i < len; i++) {
            s2.push(s.pop());
        }
        return getLastTen();
    }

    public String cursorRight(int k) {
        int len=Math.min(k,s2.size());
        for (int i = 0; i < len; i++) {
            s.push(s2.pop());
        }
        return getLastTen();
    }
}

/**
 * Your TextEditor object will be instantiated and called as such:
 * TextEditor obj = new TextEditor();
 * obj.addText(text);
 * int param_2 = obj.deleteText(k);
 * String param_3 = obj.cursorLeft(k);
 * String param_4 = obj.cursorRight(k);
 */