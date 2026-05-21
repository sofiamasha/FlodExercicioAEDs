import java.util.*;

class Hora {
    int h;
    int m;

    Hora(int h, int m) {
        this.h = h;
        this.m = m;
    }

    // quebra "10:30" na mão
    static Hora ler(String s) {

        int i = 0;
        String hs = "";
        String ms = "";

        while (s.charAt(i) != ':') {
            hs = hs + s.charAt(i);
            i++;
        }

        i++;

        while (i < s.length()) {
            ms = ms + s.charAt(i);
            i++;
        }

        int h = 0;
        int m = 0;

        // transforma string em número manualmente
        for (i = 0; i < hs.length(); i++) {
            h = h * 10 + (hs.charAt(i) - '0');
        }

        for (i = 0; i < ms.length(); i++) {
            m = m * 10 + (ms.charAt(i) - '0');
        }

        return new Hora(h, m);
    }

    String mostrar() {
        return String.format("%02d:%02d", h, m);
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

    // quebra "2020-12-31" na mão
    static Data ler(String s) {

        int i = 0;
        String as = "";
        String ms = "";
        String ds = "";

        while (s.charAt(i) != '-') {
            as = as + s.charAt(i);
            i++;
        }

        i++;

        while (s.charAt(i) != '-') {
            ms = ms + s.charAt(i);
            i++;
        }

        i++;

        while (i < s.length()) {
            ds = ds + s.charAt(i);
            i++;
        }

        int a = 0;
        int m = 0;
        int d = 0;

        for (i = 0; i < as.length(); i++) {
            a = a * 10 + (as.charAt(i) - '0');
        }

        for (i = 0; i < ms.length(); i++) {
            m = m * 10 + (ms.charAt(i) - '0');
        }

        for (i = 0; i < ds.length(); i++) {
            d = d * 10 + (ds.charAt(i) - '0');
        }

        return new Data(a, m, d);
    }

    String mostrar() {
        return String.format("%02d/%02d/%04d", d, m, a);
    }
}

class Restaurante {
    int id;
    String nome;
    String cidade;
    int capacidade;
    double avaliacao;
    String[] cozinha;
    int preco;
    Hora abre;
    Hora fecha;
    Data data;
    int aberto;

    Restaurante(int id, String nome, String cidade, int cap, double ava,
                String[] cozinha, int preco, Hora abre, Hora fecha, Data data, int aberto) {

        this.id = id;
        this.nome = nome;
        this.cidade = cidade;
        this.capacidade = cap;
        this.avaliacao = ava;
        this.cozinha = cozinha;
        this.preco = preco;
        this.abre = abre;
        this.fecha = fecha;
        this.data = data;
        this.aberto = aberto;
    }

    int getId() { return id; }
    String getNome() { return nome; }
    Data getData() { return data; }

    static Restaurante ler(String s) {

        // separa CSV na mão
        String[] p = new String[10];
        int pos = 0;
        String atual = "";

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == ',') {
                p[pos] = atual;
                pos++;
                atual = "";
            } else {
                atual = atual + s.charAt(i);
            }
        }
        p[pos] = atual;

        int id = 0;
        for (int i = 0; i < p[0].length(); i++) {
            id = id * 10 + (p[0].charAt(i) - '0');
        }

        String nome = p[1];
        String cidade = p[2];

        int cap = 0;
        for (int i = 0; i < p[3].length(); i++) {
            cap = cap * 10 + (p[3].charAt(i) - '0');
        }

        double ava = 0;
        double fator = 1;
        int decimal = 0;

        // parse manual de double
        for (int i = 0; i < p[4].length(); i++) {
            char c = p[4].charAt(i);

            if (c == '.') {
                decimal = 1;
            } else {
                if (decimal == 0) {
                    ava = ava * 10 + (c - '0');
                } else {
                    fator = fator / 10;
                    ava = ava + (c - '0') * fator;
                }
            }
        }

        String[] cozinha = p[5].split(";");
        int preco = p[6].length();

        String h1 = "";
        String h2 = "";
        int i = 0;

        while (p[7].charAt(i) != '-') {
            h1 = h1 + p[7].charAt(i);
            i++;
        }

        i++;

        while (i < p[7].length()) {
            h2 = h2 + p[7].charAt(i);
            i++;
        }

        Hora abre = Hora.ler(h1);
        Hora fecha = Hora.ler(h2);

        Data data = Data.ler(p[8]);

        int aberto = 0;
        if (p[9].compareTo("true") == 0) {
            aberto = 1;
        }

        return new Restaurante(id, nome, cidade, cap, ava, cozinha, preco, abre, fecha, data, aberto);
    }

    String mostrar() {

        String c = "";

        for (int i = 0; i < cozinha.length; i++) {
            c = c + cozinha[i];
            if (i < cozinha.length - 1) {
                c = c + ",";
            }
        }

        String precoStr = "";
        for (int i = 0; i < preco; i++) {
            precoStr = precoStr + "$";
        }

        String abertoStr;
        if (aberto == 1) {
            abertoStr = "true";
        } else {
            abertoStr = "false";
        }

        return "[" + id + " ## " + nome + " ## " + cidade + " ## " + capacidade + " ## " +
               avaliacao + " ## [" + c + "] ## " + precoStr + " ## " +
               abre.mostrar() + "-" + fecha.mostrar() + " ## " +
               data.mostrar() + " ## " + abertoStr + "]";
    }
}

class Lista {
    Restaurante[] v = new Restaurante[1000];
    int n = 0;

    void ler(String path) throws Exception {

        Scanner sc = new Scanner(new java.io.File(path));

        sc.nextLine();

        while (sc.hasNextLine()) {
            v[n] = Restaurante.ler(sc.nextLine());
            n++;
        }

        sc.close();
    }
}

/* ===== FILA CIRCULAR ===== */

class Fila {

    Restaurante[] v = new Restaurante[5];
    int inicio = 0;
    int fim = 0;
    int tamanho = 0;

    Restaurante remover() {

        Restaurante r = v[inicio];

        inicio = (inicio + 1) % 5;
        tamanho--;

        return r;
    }

    void inserir(Restaurante r) {

        if (tamanho == 5) {
            Restaurante removido = remover();
            System.out.println("(R)" + removido.getNome());
        }

        v[fim] = r;
        fim = (fim + 1) % 5;
        tamanho++;
    }

    int media() {

        int soma = 0;
        int i = inicio;

        for (int j = 0; j < tamanho; j++) {
            soma = soma + v[i].getData().a;
            i = (i + 1) % 5;
        }

        // arredondamento manual
        int media = soma / tamanho;

        if (soma % tamanho >= tamanho / 2) {
            media = media + 1;
        }

        return media;
    }

    void mostrar() {

        int i = inicio;

        for (int j = 0; j < tamanho; j++) {
            System.out.println(v[i].mostrar());
            i = (i + 1) % 5;
        }
    }
}

public class Questao13 {

    public static void main(String[] args) throws Exception {

        Lista l = new Lista();
        l.ler("/tmp/restaurantes.csv");

        Scanner sc = new Scanner(System.in);
        Fila fila = new Fila();

        int id = sc.nextInt();

        while (id != -1) {

            for (int i = 0; i < l.n; i++) {
                if (l.v[i].getId() == id) {

                    fila.inserir(l.v[i]);
                    System.out.println("(I)" + fila.media());
                    break;
                }
            }

            id = sc.nextInt();
        }

        int operacoes = sc.nextInt();

        for (int i = 0; i < operacoes; i++) {

            String comando = sc.next();

            if (comando.compareTo("I") == 0) {

                int idNovo = sc.nextInt();

                for (int j = 0; j < l.n; j++) {
                    if (l.v[j].getId() == idNovo) {

                        fila.inserir(l.v[j]);
                        System.out.println("(I)" + fila.media());
                        break;
                    }
                }

            } else if (comando.compareTo("R") == 0) {

                Restaurante r = fila.remover();
                System.out.println("(R)" + r.getNome());
            }
        }

        fila.mostrar();

        sc.close();
    }
}