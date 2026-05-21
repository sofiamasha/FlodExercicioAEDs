import java.util.Scanner;

public class ValidacaoSenha {

    // metodo que valida a senha
    public static boolean valida(String s){
        int tam = s.length();

        // se for menor que 8 nem continua
        if(tam < 8)
            return false;

        int maiuscula = 0;
        int minuscula = 0;
        int numero = 0;
        int especial = 0;

        // percorre a senha inteira
        for(int i = 0; i < tam; i++){
            char c = s.charAt(i);

            // se for letra maiuscula
            if(c >= 'A' && c <= 'Z'){
                maiuscula++;
            }
            // se for letra minuscula
            else if(c >= 'a' && c <= 'z'){
                minuscula++;
            }
            // se for numero
            else if(c >= '0' && c <= '9'){
                numero++;
            }
            // qualquer outro caractere entra como especial
            else{
                especial++;
            }
        }

        // agora verifica se tem pelo menos 1 de cada tipo
        if(maiuscula > 0 && minuscula > 0 && numero > 0 && especial > 0)
            return true;

        // se faltar algum tipo, senha ja da ivalida
        return false;
    }

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        String ve = sc.nextLine(); // le primeira linha

        // continua ate digitar FIM
        while(ve.equals("FIM") == false){

            // chama o metodo que valida a senha
            boolean resp = valida(ve);

            // imprime conforme o resultado
            if(resp == true)
                System.out.println("SIM");
            else
                System.out.println("NAO");

            // le a proxima senha
            ve = sc.nextLine();
        }

        sc.close();
    }
}