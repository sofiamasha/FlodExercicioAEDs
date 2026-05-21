/*
 * TP03 - AEDS II - PUC Minas
 * Aluno: matricula 865115
 * Questao 11 - Quicksort sobre Lista Duplamente Encadeada (Java). Ordena a lista de restaurantes pelo atributo nome utilizando particao de Lomuto sobre nos com ponteiros anterior/proximo.
 */
import java.io.*;
import java.util.Locale;

class Data {
    private int ano,mes,dia;
    public Data(int a,int m,int d){ano=a;mes=m;dia=d;}
    public static Data parseData(String s){String[] p=s.split("-"); return new Data(Integer.parseInt(p[0]),Integer.parseInt(p[1]),Integer.parseInt(p[2]));}
    public String formatar(){return String.format("%02d/%02d/%04d",dia,mes,ano);}
}
class Hora {
    private int hora,minuto;
    public Hora(int h,int m){hora=h;minuto=m;}
    public static Hora parseHora(String s){String[] p=s.split(":"); return new Hora(Integer.parseInt(p[0]),Integer.parseInt(p[1]));}
    public String formatar(){return String.format("%02d:%02d",hora,minuto);}
}
class Restaurante {
    private int id; private String nome,cidade; private int capacidade;
    private double avaliacao; private String[] tiposCozinha; private int faixaPreco;
    private Hora horarioAbertura,horarioFechamento; private Data dataAbertura; private boolean aberto;
    public int getId(){return id;} public String getNome(){return nome;} public double getAvaliacao(){return avaliacao;}
    public static Restaurante parseRestaurante(String s){
        String[] p=s.split(","); Restaurante r=new Restaurante();
        r.id=Integer.parseInt(p[0].trim()); r.nome=p[1].trim(); r.cidade=p[2].trim();
        r.capacidade=Integer.parseInt(p[3].trim()); r.avaliacao=Double.parseDouble(p[4].trim());
        r.tiposCozinha=p[5].trim().split(";"); r.faixaPreco=p[6].trim().length();
        String[] h=p[7].trim().split("-");
        r.horarioAbertura=Hora.parseHora(h[0]); r.horarioFechamento=Hora.parseHora(h[1]);
        r.dataAbertura=Data.parseData(p[8].trim()); r.aberto=Boolean.parseBoolean(p[9].trim());
        return r;
    }
    public String formatar(){
        StringBuilder tc=new StringBuilder("[");
        for(int i=0;i<tiposCozinha.length;i++){if(i>0)tc.append(","); tc.append(tiposCozinha[i]);}
        tc.append("]");
        StringBuilder d=new StringBuilder(); for(int i=0;i<faixaPreco;i++)d.append("$");
        return String.format(Locale.US, "[%d ## %s ## %s ## %d ## %.1f ## %s ## %s ## %s-%s ## %s ## %s]",
            id,nome,cidade,capacidade,avaliacao,tc.toString(),d.toString(),
            horarioAbertura.formatar(),horarioFechamento.formatar(),dataAbertura.formatar(),aberto?"true":"false");
    }
}
class ColecaoRestaurantes {
    private int tamanho=0; private Restaurante[] restaurantes=new Restaurante[2000];
    public int getTamanho(){return tamanho;}
    public void lerCsv(String path) throws IOException {
        BufferedReader br=new BufferedReader(new FileReader(path));
        String l; boolean first=true;
        while((l=br.readLine())!=null){
            if(l.isEmpty()) continue;
            if(first){first=false; if(!Character.isDigit(l.charAt(0))) continue;}
            restaurantes[tamanho++]=Restaurante.parseRestaurante(l);
        } br.close();
    }
    public static ColecaoRestaurantes lerCsv() throws IOException {
        ColecaoRestaurantes c=new ColecaoRestaurantes(); c.lerCsv("/tmp/restaurantes.csv"); return c;
    }
    public Restaurante buscarPorId(int id){for(int i=0;i<tamanho;i++)if(restaurantes[i].getId()==id)return restaurantes[i]; return null;}
}

class No {
    Restaurante restaurante;
    No anterior, proximo;
    No(Restaurante r) { restaurante = r; }
}

class ListaDupla {
    No primeiro, ultimo; // primeiro é descritor
    int tamanho;
    public ListaDupla() { primeiro = new No(null); ultimo = primeiro; }
    public void inserirFim(Restaurante r) {
        No n = new No(r); n.anterior = ultimo; ultimo.proximo = n; ultimo = n; tamanho++;
    }
    public void mostrar() {
        for (No n = primeiro.proximo; n != null; n = n.proximo)
            System.out.println(n.restaurante.formatar());
    }
}

public class Main {
    static long comparacoes = 0, movimentacoes = 0;
    static final String MATRICULA = "865115";

    static void swap(No a, No b) {
        Restaurante t = a.restaurante;
        a.restaurante = b.restaurante;
        b.restaurante = t;
        movimentacoes += 3;
    }

    static int cmp(Restaurante a, Restaurante b) {
        if (a.getAvaliacao() < b.getAvaliacao()) return -1;
        if (a.getAvaliacao() > b.getAvaliacao()) return 1;
        return a.getNome().compareTo(b.getNome());
    }

    // Particao Lomuto: pivo é o ultimo elemento da faixa [esq..dir]
    static No particionar(No esq, No dir) {
        Restaurante pivo = dir.restaurante;
        No i = esq.anterior;
        for (No j = esq; j != dir; j = j.proximo) {
            comparacoes++;
            if (cmp(j.restaurante, pivo) <= 0) {
                i = (i == null) ? esq : i.proximo;
                if (i != j) swap(i, j);
            }
        }
        i = (i == null) ? esq : i.proximo;
        if (i != dir) swap(i, dir);
        return i;
    }

    static void quicksort(No esq, No dir) {
        if (esq == null || dir == null || esq == dir) return;
        // checar se dir vem antes de esq (faixa vazia)
        if (dir.proximo == esq) return;
        No p = particionar(esq, dir);
        if (p != esq && p.anterior != null && p.anterior != esq.anterior)
            quicksort(esq, p.anterior);
        if (p != dir && p.proximo != null)
            quicksort(p.proximo, dir);
    }

    public static void main(String[] args) throws IOException {
        ColecaoRestaurantes col = ColecaoRestaurantes.lerCsv();
        ListaDupla lista = new ListaDupla();
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String l;
        while ((l = br.readLine()) != null) {
            l = l.trim();
            if (l.equals("-1")) break;
            if (l.isEmpty()) continue;
            Restaurante r = col.buscarPorId(Integer.parseInt(l));
            if (r != null) lista.inserirFim(r);
        }
        long t0 = System.nanoTime();
        if (lista.tamanho > 1) quicksort(lista.primeiro.proximo, lista.ultimo);
        long t1 = System.nanoTime();
        lista.mostrar();
        double tempo = (t1 - t0) / 1e9;
        try (PrintWriter pw = new PrintWriter(new FileWriter(MATRICULA + "_quicksort_flexivel.txt"))) {
            pw.printf(Locale.US, "%s\t%d\t%d\t%.6f%n", MATRICULA, comparacoes, movimentacoes, tempo);
        }
    }
}

