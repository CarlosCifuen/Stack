public class PostfixCalculator implements IPostfixCalculator {

    private final IStack<Integer> stack;

    public PostfixCalculator(IStack<Integer> stack) {
        this.stack = stack;
    }

    @Override
    public int evaluate(String expression) {
        stack.clear();
        String[] tokens = expression.trim().split("\\s+");

        for (String token : tokens) {
            if (token.length() == 1 && Character.isDigit(token.charAt(0))) {
                stack.push(Integer.parseInt(token));
            } else if (token.length() == 1 && "+-*/".contains(token)) {
                if (stack.size() < 2) {
                    throw new PostfixException("Operandos insuficientes.");
                }
                int b = stack.pop();
                int a = stack.pop();
                int r;
                switch (token.charAt(0)) {
                    case '+': r = a + b; break;
                    case '-': r = a - b; break;
                    case '*': r = a * b; break;
                    case '/':
                        if (b == 0) throw new PostfixException("División entre cero.");
                        r = a / b; break;
                    default: throw new PostfixException("Operador inválido.");
                }
                stack.push(r);
            } else {
                throw new PostfixException("Token inválido: " + token);
            }
        }

        if (stack.size() != 1) {
            throw new PostfixException("Expresión inválida.");
        }

        return stack.pop();
    }
}