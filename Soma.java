import java.util.Scanner;

public class Soma {

    // soma os digitos usando a string 
    public static int soma(String s, int i){

        if(i >= s.length()){
            return 0;
        }

        char c = s.charAt(i);

        if(c >= '0' && c <= '9'){
            int valor = c - '0';
            return valor + soma(s, i + 1);
        }

        return soma(s, i + 1);
    }

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        // enquanto tiver linha pra ler
        while(sc.hasNextLine()){

            String entrada = sc.nextLine();

            int resp = soma(entrada, 0);

            System.out.println(resp);
        }

        sc.close();
    }
}