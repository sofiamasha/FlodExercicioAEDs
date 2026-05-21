import java.util.Scanner;

public class InversaoString {

    // metodo recursivo pra inverter a string
    public static String inverter(String s, int i){

        // quando chega no final, começa a voltar
        if(i >= s.length()){
            return "";
        }

        // vai indo ate o final e depois volta indo ao contrario
        String resp = inverter(s, i + 1) + s.charAt(i);

        return resp;
    }

    // verifica se é FIM
    public static boolean Fim(String s){
        return (s.length() == 3 && s.charAt(0)=='F' && s.charAt(1)=='I' && s.charAt(2)=='M');
    }

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        String entrada = sc.nextLine(); // le a primeira linha

        // le ate FIM
        while(Fim(entrada) == false){

            String resp = inverter(entrada, 0); // chama o metodo

            System.out.println(resp);

            entrada = sc.nextLine(); // le a proxima linha
        }

        sc.close();
    }
}