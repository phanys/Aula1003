import java.util.Scanner;

public class exercicio27 {
    static void main() {
        Scanner ler = new Scanner(System.in);

        System.out.println("Informe teu nome: ");
        String nome = ler.nextLine();

        boolean inicioA = nome.startsWith("A");
        boolean inicioa = nome.startsWith("a");

        if (inicioA || inicioa){
            System.out.println("Seu nome começa com A");
        }else{
            System.out.println("Seu nome não começa com a letra A");
        }

    }
}
