import java.util.Scanner;

public class Main {

    static char[] pilha;
    static int topo;

    static void empilhar(char c) {
        pilha[++topo] = c;
    }

    static char desempilhar() {
        return pilha[topo--];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (sc.hasNextLine()) {
            String linha = sc.nextLine();
            pilha = new char[linha.length() + 1];
            topo = -1;
            boolean correto = true;
            int i = 0;
            while (i < linha.length() && correto) {
                if (linha.charAt(i) == '(') {
                    empilhar('(');
                } else if (linha.charAt(i) == ')') {
                    if (topo == -1) {
                        correto = false;
                    } else {
                        desempilhar();
                    }
                }
                i++;
            }
            if (topo != -1) {
                correto = false;
            }
            if (correto) {
                System.out.println("correct");
            } else {
                System.out.println("incorrect");
            }
        }
        sc.close();
    }
}
