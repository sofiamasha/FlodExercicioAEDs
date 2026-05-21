import java.util.Scanner;

public class MeuPrimeiroJava {

    public static int ehPalindromo(String s) {
        int i = 0;
        int j = s.length() - 1;
        int palindromo = 1;

        while (i < j) {
            if (s.charAt(i) != s.charAt(j)) {
                palindromo = 0;
                break;
            }
            i++;
            j--;
        }

        return palindromo;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            String s = sc.nextLine();

            if (s.equals("FIM")) {
                break;
            }

            if (ehPalindromo(s) == 1) {
                System.out.println("SIM");
            } else {
                System.out.println("NAO");
            }
        }

        sc.close();
    }
}
