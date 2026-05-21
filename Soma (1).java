import java.util.Scanner;

class Soma { 
    static int muda(String linha) {
        int num = Integer.parseInt(linha);
        return conta(Math.abs(num));
    }

    static int conta(int num) {
        if (num < 10) return num;
        else return ((num % 10) + conta(num / 10));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (sc.hasNextLine()) {
            String linha = sc.nextLine();

            if (linha.equals("FIM")) break;

            System.out.println(muda(linha));
        }

        sc.close();
    }
}