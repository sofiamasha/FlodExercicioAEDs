import java.util.*;

class Hora {
    int h;
    int m;

    Hora(int h, int m) {
        this.h = h;
        this.m = m;
    }

    static Hora ler(String s) {
        int i = 0;
        String hs = "";
        String ms = "";

        while (s.charAt(i) != ':') {
            hs += s.charAt(i);
            i++;
        }

        i++;

        while (i < s.length()) {
            ms += s.charAt(i);
            i++;
        }

        int h = 0;
        for (i = 0; i < hs.length(); i++) {
            h = h * 10 + (hs.charAt(i) - '0');
        }

        int m = 0;
        for (i = 0; i < ms.length(); i++) {
            m = m * 10 + (ms.charAt(i) - '0');
        }

        return new Hora(h, m);
    }

    String mostrar() {
        String sh = "";
        String sm = "";

        if (h < 10) sh = "0" + h;
        else sh = "" + h;

        if (m < 10) sm = "0" + m;
        else sm = "" + m;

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

    static Data ler(String s) {
        String as = "";
        String ms = "";
        String ds = "";

        int i = 0;

        while (s.charAt(i) != '-') {
            as += s.charAt(i);
            i++;
        }

        i++;

        while (s.charAt(i) != '-') {
            ms += s.charAt(i);
            i++;
        }

        i++;

        while (i < s.length()) {
            ds += s.charAt(i);
            i++;
        }

        int a = 0;
        for (i = 0; i < as.length(); i++) {
            a = a * 10 + (as.charAt(i) - '0');
        }

        int m = 0;
        for (i = 0; i < ms.length(); i++) {
            m = m * 10 + (ms.charAt(i) - '0');
        }

        int d = 0;
        for (i = 0; i < ds.length(); i++) {
            d = d * 10 + (ds.charAt(i) - '0');
        }

        return new Data(a, m, d);
    }

    String mostrar() {
        String sd = "";
        String sm = "";
        String sa = "" + a;

        if (d < 10) sd = "0" + d;
        else sd = "" + d;

        if (m < 10) sm = "0" + m;
        else sm = "" + m;

        return sd + "/" + sm + "/" + sa;
    }
}

class Restaurante {
    int id;
    String nome;
    String cidade;
    int capacidade;
    double avaliacao;
    String[] cozinha;
    int qtd;
    int preco;
    Hora abre;
    Hora fecha;
    Data data;
    int aberto;

    Restaurante(int id, String nome, String cidade, int cap, double ava,
                String[] cozinha, int qtd, int preco, Hora abre, Hora fecha, Data data, int aberto) {

        this.id = id;
        this.nome = nome;
        this.cidade = cidade;
        this.capacidade = cap;
        this.avaliacao = ava;
        this.cozinha = cozinha;
        this.qtd = qtd;
        this.preco = preco;
        this.abre = abre;
        this.fecha = fecha;
        this.data = data;
        this.aberto = aberto;
    }

    int getId() { return id; }
    String getCidade() { return cidade; }

    static Restaurante ler(String s) {

        String[] p = new String[10];
        int pos = 0;
        String atual = "";

        // separa por virgula manual
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == ',') {
                p[pos] = atual;
                pos++;
                atual = "";
            } else {
                atual += s.charAt(i);
            }
        }
        p[pos] = atual;

        // id 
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

        // separa cozinhas 
        String[] coz = new String[20];
        int qtd = 0;
        String temp = "";

        for (int i = 0; i < p[5].length(); i++) {
            if (p[5].charAt(i) == ';') {
                coz[qtd] = temp;
                qtd++;
                temp = "";
            } else {
                temp += p[5].charAt(i);
            }
        }
        coz[qtd] = temp;
        qtd++;

        // preco
        int preco = p[6].length();

        // horario
        String h1 = "";
        String h2 = "";
        int i = 0;

        while (p[7].charAt(i) != '-') {
            h1 += p[7].charAt(i);
            i++;
        }

        i++;

        while (i < p[7].length()) {
            h2 += p[7].charAt(i);
            i++;
        }

        Hora abre = Hora.ler(h1);
        Hora fecha = Hora.ler(h2);

        Data data = Data.ler(p[8]);

        int aberto = 0;
        if (p[9].equals("true")) {
            aberto = 1;
        }

        return new Restaurante(id, nome, cidade, cap, ava, coz, qtd, preco, abre, fecha, data, aberto);
    }

    String mostrar() {

        String c = "";

        for (int i = 0; i < qtd; i++) {
            c += cozinha[i];
            if (i < qtd - 1) c += ",";
        }

        String precoStr = "";
        for (int i = 0; i < preco; i++) precoStr += "$";

        String abertoStr;
        if (aberto == 1) abertoStr = "true";
        else abertoStr = "false";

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

public class Questao04 {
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

        Restaurante[] sel = new Restaurante[n];
        int t = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < l.n; j++) {
                if (l.v[j].getId() == ids[i]) {
                    sel[t] = l.v[j];
                    t++;
                    break;
                }
            }
        }

        // insertion sort por cidade
        for (int i = 1; i < t; i++) {

            Restaurante atual = sel[i];
            int j = i - 1;

            while (j >= 0 && sel[j].getCidade().compareTo(atual.getCidade()) > 0) {
                sel[j + 1] = sel[j];
                j--;
            }

            sel[j + 1] = atual;
        }

        for (int i = 0; i < t; i++) {
            System.out.println(sel[i].mostrar());
        }

        sc.close();
    }
}