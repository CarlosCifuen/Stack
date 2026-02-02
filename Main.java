import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        IStack<Integer> stack = new StackVector<>();
        IPostfixCalculator calc = new PostfixCalculator(stack);

        try (BufferedReader br = new BufferedReader(new FileReader("datos.txt"))) {
            String line;
            int i = 1;
            while ((line = br.readLine()) != null) {
                try {
                    int result = calc.evaluate(line);
                    System.out.println("Línea " + i + ": " + result);
                } catch (RuntimeException e) {
                    System.out.println("Línea " + i + ": ERROR -> " + e.getMessage());
                }
                i++;
            }
        } catch (IOException e) {
            System.out.println("Error al leer el archivo.");
        }
    }
}