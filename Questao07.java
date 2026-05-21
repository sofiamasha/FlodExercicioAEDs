import java.util.*;

class Hora {
    int h;
    int m;

    Hora(int h, int m) {
        this.h = h;
        this.m = m;
    }

    // transforma string em numero 
    static int numero(String s) {
        int num = 0;

        for (int i = 0; i < s.length(); i++) {
            num = num * 10 + (s.charAt(i) - '0');
        }

        return num;
    }

    // separa 10:30 em hora e minuto
    static Hora ler(String s) {
        String hs = "";
        String ms = "";
        int i = 0;

        // vai pegando até achar :
        while (s.charAt(i) != ':') {
            hs += s.charAt(i);
            i++;
        }

        i++; // pula :

        // pega o resto q é o minuto
        while (i < s.length()) {
            ms += s.charAt(i);
            i++;
        }

        int h = numero(hs);
        int m = numero(ms);

        return new Hora(h, m);
    }

    String mostrar() {
        String sh;
        String sm;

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

    // separa 2028-12-23
    static Data ler(String s) {
        String as = "";
        String ms = "";
        String ds = "";

        int i = 0;

        // ano
        while (s.charAt(i) != '-') {
            as += s.charAt(i);
            i++;
        }

        i++;

        // mes
        while (s.charAt(i) != '-') {
            ms += s.charAt(i);
            i++;
        }

        i++;

        // dia
        while (i < s.length()) {
            ds += s.charAt(i);
            i++;
        }

        int a = Hora.numero(as);
        int m = Hora.numero(ms);
        int d = Hora.numero(ds);

        return new Data(a, m, d);
    }

    String mostrar() {
        String sd;
        String sm;
        String sa = "" + a;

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

        return sd + "/" + sm + "/" + sa;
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

    // converte p double 
    static double numeroReal(String s) {
        double num = 0;
        double fator = 1;
        int decimal = 0;

        // aq separa parte inteira da decimal
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (c == '.') {
                decimal = 1;
            } else {
                if (decimal == 0) {
                    num = num * 10 + (c - '0');
                } else {
                    fator = fator / 10;
                    num = num + (c - '0') * fator;
                }
            }
        }

        return num;
    }

    // quebra linha do csv 
    static Restaurante ler(String s) {

        String[] p = new String[10];
        int pos = 0;
        String atual = "";

        // percorre td e separa quando acha ,
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == ',') {
                p[pos] = atual;
                atual = "";
                pos++;
            } else {
                atual += s.charAt(i);
            }
        }
        p[pos] = atual;

        Restaurante r = new Restaurante();

        r.id = Hora.numero(p[0]);
        r.nome = p[1];
        r.cidade = p[2];
        r.capacidade = Hora.numero(p[3]);
        r.avaliacao = numeroReal(p[4]);

        // separa cozinhas usando ;
        String temp = "";
        int qtd = 0;

        for (int i = 0; i < p[5].length(); i++) {
            if (p[5].charAt(i) == ';') {
                r.cozinha[qtd] = temp;
                temp = "";
                qtd++;
            } else {
                temp += p[5].charAt(i);
            }
        }

        r.cozinha[qtd] = temp;
        qtd++;

        r.qtd = qtd;

        // preco é quantidade de $
        r.preco = p[6].length();

        String h1 = "";
        String h2 = "";
        int i = 0;

        // separa horario no -
        while (p[7].charAt(i) != '-') {
            h1 += p[7].charAt(i);
            i++;
        }

        i++;

        while (i < p[7].length()) {
            h2 += p[7].charAt(i);
            i++;
        }

        r.abre = Hora.ler(h1);
        r.fecha = Hora.ler(h2);

        r.data = Data.ler(p[8]);

        // transforma true oy false
        if (p[9].compara("true") == 0) {
            r.aberto = 1;
        } else {
            r.aberto = 0;
        }

        return r;
    }

    String mostrar() {

        String c = "";

        // junta lista de cozinhas
        for (int i = 0; i < qtd; i++) {
            c += cozinha[i];
            if (i < qtd - 1) {
                c += ",";
            }
        }

        String precoStr = "";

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

public class Questao07 {

    static void merge(Restaurante[] arr, int ini, int meio, int fim) {

        int tam1 = meio - ini + 1;
        int tam2 = fim - meio;

        Restaurante[] esq = new Restaurante[tam1];
        Restaurante[] dir = new Restaurante[tam2];

        for (int i = 0; i < tam1; i++) {
            esq[i] = arr[ini + i];
        }

        for (int i = 0; i < tam2; i++) {
            dir[i] = arr[meio + 1 + i];
        }

        int i = 0;
        int j = 0;
        int k = ini;

        // vai comparando cidade e nome
        while (i < tam1 && j < tam2) {

            int cmp = esq[i].cidade.compara(dir[j].cidade);

            if (cmp < 0 || (cmp == 0 && esq[i].nome.compara(dir[j].nome) <= 0)) {
                arr[k] = esq[i];
                i++;
            } else {
                arr[k] = dir[j];
                j++;
            }
            k++;
        }

        while (i < tam1) {
            arr[k] = esq[i];
            i++;
            k++;
        }

        while (j < tam2) {
            arr[k] = dir[j];
            j++;
            k++;
        }
    }

    static void mergesort(Restaurante[] arr, int ini, int fim) {
        if (ini < fim) {
            int meio = (ini + fim) / 2;

            mergesort(arr, ini, meio);
            mergesort(arr, meio + 1, fim);

            merge(arr, ini, meio, fim);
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

        // pega os restaurantes escolhidos
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < l.n; j++) {
                if (l.v[j].id == ids[i]) {
                    arr[t] = l.v[j];
                    t++;
                    break;
                }
            }
        }

        mergesort(arr, 0, t - 1);

        for (int i = 0; i < t; i++) {
            System.out.println(arr[i].mostrar());
        }

        sc.close();
    }
}