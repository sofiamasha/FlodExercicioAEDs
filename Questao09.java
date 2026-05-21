import java.util.*;
import java.io.*;

class Hora {
    int h;
    int m;

    Hora(int h, int m) {
        this.h = h;
        this.m = m;
    }

    // transforma uma string em numero multiplicando por 10 e somando cada digito
    static int numero(String s) {
        int valor = 0;

        for (int i = 0; i < s.length(); i++) {
            valor = valor * 10 + (s.charAt(i) - '0');
        }

        return valor;
    }

    // separa 10:30 em hora e minuto
    static Hora ler(String s) {
        String parteHora = "";
        String parteMin = "";
        int i = 0;

        // pega tudo antes do :
        while (s.charAt(i) != ':') {
            parteHora += s.charAt(i);
            i++;
        }

        i++; // pula o :

        // pega o resto (minutos)
        while (i < s.length()) {
            parteMin += s.charAt(i);
            i++;
        }

        int h = numero(parteHora);
        int m = numero(parteMin);

        return new Hora(h, m);
    }

    String mostrar() {
        String sh = "";
        String sm = "";

        // se for menor que 10 coloca zero na frente
        if (h < 10) {
            sh = "0" + h;
        } else {
            sh = "" + h;
        }

        if (m < 10) {
            sm = "0" + m;
        } else {
            sm = "" + m;
        }

        return sh + ":" + sm;
    }
}

class Data {
    int d;
    int m;
    int a;

    Data(int a, int m, int d) {
        this.a = a;
        this.m = m;
        this.d = d;
    }

    // separa "2020-12-25" manualmente
    static Data ler(String s) {
        String anoStr = "";
        String mesStr = "";
        String diaStr = "";

        int i = 0;

        // pega o ano até o primeiro -
        while (s.charAt(i) != '-') {
            anoStr += s.charAt(i);
            i++;
        }

        i++;

        // pega o mes
        while (s.charAt(i) != '-') {
            mesStr += s.charAt(i);
            i++;
        }

        i++;

        // pega o dia
        while (i < s.length()) {
            diaStr += s.charAt(i);
            i++;
        }

        int a = Hora.numero(anoStr);
        int m = Hora.numero(mesStr);
        int d = Hora.numero(diaStr);

        return new Data(a, m, d);
    }

    String mostrar() {
        String sd = "";
        String sm = "";

        if (d < 10) {
            sd = "0" + d;
        } else {
            sd = "" + d;
        }

        if (m < 10) {
            sm = "0" + m;
        } else {
            sm = "" + m;
        }

        return sd + "/" + sm + "/" + a;
    }
}

class Restaurante {
    int id;
    String nome;
    String cidade;
    int capacidade;
    double avaliacao;
    String[] cozinha = new String[10];
    int qtd;
    int preco;
    Hora abre;
    Hora fecha;
    Data data;
    int aberto;

    static Restaurante ler(String linha) {

        Restaurante r = new Restaurante();

        String[] campos = new String[10];
        int pos = 0;
        String atual = "";

        // quebra a linha manualmente pelas virgulas
        // cada pedaço vira um campo do csv
        for (int i = 0; i < linha.length(); i++) {
            if (linha.charAt(i) == ',') {
                campos[pos] = atual;
                atual = "";
                pos++;
            } else {
                atual += linha.charAt(i);
            }
        }
        campos[pos] = atual;

        // converte id
        r.id = Hora.numero(campos[0]);

        r.nome = campos[1];
        r.cidade = campos[2];

        r.capacidade = Hora.numero(campos[3]);

        // conversão manual do double (tipo 4.5)
        String notaStr = campos[4];
        double valor = 0;
        double divisor = 1;
        int passouPonto = 0;

        for (int i = 0; i < notaStr.length(); i++) {

            if (notaStr.charAt(i) == '.') {
                passouPonto = 1;
            } else {
                int num = notaStr.charAt(i) - '0';

                if (passouPonto == 0) {
                    valor = valor * 10 + num;
                } else {
                    divisor = divisor * 10;
                    valor = valor + (num / divisor);
                }
            }
        }

        r.avaliacao = valor;

        // separa cozinhas pelo ;
        String aux = "";
        r.qtd = 0;

        for (int i = 0; i < campos[5].length(); i++) {

            if (campos[5].charAt(i) == ';') {
                r.cozinha[r.qtd] = aux;
                r.qtd++;
                aux = "";
            } else {
                aux += campos[5].charAt(i);
            }
        }

        // ultimo tipo
        r.cozinha[r.qtd] = aux;
        r.qtd++;

        r.preco = campos[6].length();

        // separa horario (10:00-22:00)
        String h1 = "";
        String h2 = "";
        int i = 0;

        while (campos[7].charAt(i) != '-') {
            h1 += campos[7].charAt(i);
            i++;
        }

        i++;

        while (i < campos[7].length()) {
            h2 += campos[7].charAt(i);
            i++;
        }

        r.abre = Hora.ler(h1);
        r.fecha = Hora.ler(h2);

        r.data = Data.ler(campos[8]);

        // verifica se é true (bem simples, só olha o começo)
        if (campos[9].length() == 4 && campos[9].charAt(0) == 't') {
            r.aberto = 1;
        } else {
            r.aberto = 0;
        }

        return r;
    }

    String mostrar() {

        String lista = "";

        // junta as cozinhas com virgula
        for (int i = 0; i < qtd; i++) {
            lista += cozinha[i];
            if (i < qtd - 1) {
                lista += ",";
            }
        }

        String precoStr = "";

        // monta $$$
        for (int i = 0; i < preco; i++) {
            precoStr += "$";
        }

        String abertoStr;
        if (aberto == 1) {
            abertoStr = "true";
        } else {
            abertoStr = "false";
        }

        return "[" + id + " ## " + nome + " ## " + cidade + " ## " + capacidade + " ## " +
               avaliacao + " ## [" + lista + "] ## " + precoStr + " ## " +
               abre.mostrar() + "-" + fecha.mostrar() + " ## " +
               data.mostrar() + " ## " + abertoStr + "]";
    }
}

class Lista {
    Restaurante[] v = new Restaurante[1000];
    int n = 0;

    void ler(String path) throws Exception {
        Scanner sc = new Scanner(new File(path));

        sc.nextLine(); // pula cabeçalho

        while (sc.hasNextLine()) {
            v[n] = Restaurante.ler(sc.nextLine());
            n++;
        }

        sc.close();
    }
}

public class Questao09 {

    // compara por data e depois por nome
    static int comparar(Restaurante a, Restaurante b) {

        if (a.data.a != b.data.a) {
            return a.data.a - b.data.a;
        }

        if (a.data.m != b.data.m) {
            return a.data.m - b.data.m;
        }

        if (a.data.d != b.data.d) {
            return a.data.d - b.data.d;
        }

        // desempate pelo nome
        return a.nome.compareTo(b.nome);
    }

    // organiza o heap empurra o maior pra cima
    static void heapify(Restaurante[] arr, int n, int i) {

        int maior = i;
        int esq = 2 * i + 1;
        int dir = 2 * i + 2;

        if (esq < n && comparar(arr[esq], arr[maior]) > 0) {
            maior = esq;
        }

        if (dir < n && comparar(arr[dir], arr[maior]) > 0) {
            maior = dir;
        }

        if (maior != i) {

            Restaurante temp = arr[i];
            arr[i] = arr[maior];
            arr[maior] = temp;

            // continua ajustando embaixo
            heapify(arr, n, maior);
        }
    }

    static void heapsort(Restaurante[] arr, int n) {

        // monta o heap
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }

        // vai tirando o maior e jogando pro final
        for (int i = n - 1; i > 0; i--) {

            Restaurante temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;

            heapify(arr, i, 0);
        }
    }

    public static void main(String[] args) throws Exception {

        Lista l = new Lista();
        l.ler("/tmp/restaurantes.csv");

        Scanner sc = new Scanner(System.in);

        int[] ids = new int[1000];
        int n = 0;

        int id = sc.nextInt();

        while (id != -1) {
            ids[n] = id;
            n++;
            id = sc.nextInt();
        }

        Restaurante[] arr = new Restaurante[n];
        int t = 0;

        // filtra os restaurantes escolhidos
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < l.n; j++) {
                if (l.v[j].id == ids[i]) {
                    arr[t] = l.v[j];
                    t++;
                    break;
                }
            }
        }

        heapsort(arr, t);

        for (int i = 0; i < t; i++) {
            System.out.println(arr[i].mostrar());
        }

        sc.close();
    }
}