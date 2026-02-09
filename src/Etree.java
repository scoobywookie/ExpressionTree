
public class Etree {
    private final String prefixExpression;
    private final String operators = "+-*/%hnf";
    private final String unary = "nf";
    Enode root;
    private int pIndex;

    public Etree(String prefixExpression) {
        this.prefixExpression = prefixExpression;
        pIndex = 0;
        root = buildTree();
    }

    private Enode buildTree() {
        if (pIndex >= prefixExpression.length()) return null;

        char c = prefixExpression.charAt(pIndex++);
        Enode node = new Enode(c);

        if (operators.indexOf(c) != -1) {
            node.left = buildTree();
            if (unary.indexOf(c) == -1) node.right = buildTree();
        }

        return node;
    }

    public int evaluate() {return evaluate(root);}

    public int evaluate(Enode curr) {
        if (curr == null) return 0;

        if (operators.indexOf(curr.symbol) == -1) return curr.symbol - '0';

        int left = evaluate(curr.left);

        if (curr.symbol == 'n') return -left;
        if (curr.symbol == 'f') return factorial(left);

        int right = evaluate(curr.right);

        if (curr.symbol == '+') return left + right;
        if (curr.symbol == '-') return left - right;
        if (curr.symbol == '*') return left * right;
        if (curr.symbol == '/') return left / right;
        if (curr.symbol == '%') return left % right;
        if (curr.symbol == 'h') return (int)Math.sqrt(left * left + right * right);

        return 0;
    }

    public int factorial(int n) {
        if (n < 2) return 1;
        return n * factorial(--n);
    }
}