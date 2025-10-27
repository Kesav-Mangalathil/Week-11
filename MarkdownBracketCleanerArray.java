public class MarkdownBracketCleanerArray {

    public static String cleanMarkdownBrackets(String s) {
        int n = s.length();
        boolean[] delete = new boolean[n];
        int[] openStack = new int[n];
        int[] starStack = new int[n];
        int topOpen = -1, topStar = -1;

        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);

            if (c == '(' || c == '[' || c == '{' || c == '<') {
                openStack[++topOpen] = i;
            } else if (c == '*') {
                starStack[++topStar] = i;
            } else if (c == ')' || c == ']' || c == '}' || c == '>') {
                if (topOpen >= 0 && isMatching(s.charAt(openStack[topOpen]), c)) {
                    topOpen--;
                } else if (topStar >= 0) {
                    topStar--;
                } else {
                    delete[i] = true;
                }
            }
        }

        while (topOpen >= 0) {
            if (topStar < 0 || starStack[topStar] < openStack[topOpen]) {
                delete[openStack[topOpen--]] = true;
            } else {
                topStar--;
                topOpen--;
            }
        }

        StringBuilder result = new StringBuilder();
        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            if (!delete[i] && c != '*') {
                result.append(c);
            }
        }

        return result.toString();
    }

    private static boolean isMatching(char open, char close) {
        return (open == '(' && close == ')') ||
               (open == '[' && close == ']') ||
               (open == '{' && close == '}') ||
               (open == '<' && close == '>');
    }

    public static void main(String[] args) {
        System.out.println(cleanMarkdownBrackets("The sum is (a[b*c] + d)"));
        System.out.println(cleanMarkdownBrackets("<[*(])>"));
        System.out.println(cleanMarkdownBrackets("hello*)("));
    }
}
