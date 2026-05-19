import java.util.Random;

public class Main {
    public static void main(String[] args) throws Exception {
        Random rnd = new Random();

        AlgarismoFactory factory = new AlgarismoFactory();

        String numero = "";
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                int n = rnd.nextInt(10);
                factory.getAlgarismo(n).operacao();
                numero = numero + Integer.toString(n);
            }
            System.out.println("\n"+numero);
            numero = "";
        }
    }
}
