import java.util.Scanner;

/**
 * Validação de Senha
 * @author Lanna Santos da Silva
 */

class ValidacaoSenha {

    static boolean valido(String senha) {
        int M = 0, m = 0, num = 0, esp = 0;
        
        // precisa ter pelo menos 8 caracteres
        if(senha.length()<8){
            return false;
        }

        for (int i = 0; i < senha.length(); i++) {
            char c = senha.charAt(i);

            // se for número
            if (c >= '0' && c <= '9') {
                num++;
            } 
            // se for especial permitido
            else if (c == '@' || c == '!' || c == '#' || c == '^') {
                esp++;
            } 
            // se for maiúscula
            else if (c >= 'A' && c <= 'Z') {
                M++;
            } 
            // se for minúscula
            else if (c >= 'a' && c <= 'z') {
                m++;
            }
        }

        if (num == 0 || esp == 0 || M == 0 || m == 0) {
            return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // lê primeira senha
        String senha = sc.next();

        // loop até aparecer FIM
        while (!senha.equals("FIM")) {

            // testa e imprime
            if (valido(senha)) {
                System.out.println("SIM");
            } else {
                System.out.println("NAO");
            }

            // próxima entrada
            senha = sc.next();
        }

        sc.close();
    }
}