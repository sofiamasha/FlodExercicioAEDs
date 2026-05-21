import java.util.Scanner;

public class InversaoString {

    // Inverte a string corretamente
    public static String inverter(String str, int i) {

       
        if (i >= str.length()) {
            return "";
        }

        // Vai até o final e volta montando invertido
        return inverter(str, i + 1) + str.charAt(i);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String entrada;

        while (!(entrada = sc.nextLine()).equals("FIM")) {
            System.out.println(inverter(entrada, 0));
        }

        sc.close();
    }
}