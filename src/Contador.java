import java.util.Scanner;

public class Contador {
    public static void main(String[] args) {
        Scanner terminal = new Scanner(System.in);

        System.out.println("Desafio Controle de Fluxo");
        System.out.println("Informe o PRIMEIRO número: ");
        int parametroUm = terminal.nextInt();
        System.out.println();

        System.out.println("Informe o SEGUNDO número:");
        int parametroDois = terminal.nextInt();
        System.out.println();


        try {
            contar(parametroUm, parametroDois);
        } catch (ParametrosInvalidosException e) {
            System.out.println(e.getMessage());
        }
    }

    static void contar(int parametroUm, int parametroDois)
            throws ParametrosInvalidosException {

        if (parametroUm > parametroDois) {
            throw new ParametrosInvalidosException(
                    "O segundo parâmetro deve ser maior que o primeiro");
        }

        int contagem = parametroDois - parametroUm;

        for (int i = 1; i <= contagem; i++) {
            /*
              eu tomei a liberdade de incluir na parte final um contexto a mais
              por que não achei que faria sentido imprimir uma quantidade de números
              e não os números que estão entre um e outro.
            */
            System.out.println("Imprimindo o número " + i + " => "  + (parametroUm+i));
        }
    }

}
