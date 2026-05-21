/*
 * TP03 - AEDS II - PUC Minas
 * Aluno: matricula 865115
 * Questao 12 - Arvore Binaria de Pesquisa (Java). Insere restaurantes pelo nome (sem repeticao) e responde consultas mostrando o caminho percorrido (raiz, esq, dir) seguido de SIM/NAO.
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
    public int getId(){return id;} public String getNome(){return nome;}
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
    No esquerda, direita;
    No(Restaurante r) { restaurante = r; }
}

class ArvoreBinaria {
    private No raiz;

    public void inserir(Restaurante r) { raiz = inserir(raiz, r); }
    private No inserir(No n, Restaurante r) {
        if (n == null) return new No(r);
        int c = r.getNome().compareTo(n.restaurante.getNome());
        if (c < 0) n.esquerda = inserir(n.esquerda, r);
        else if (c > 0) n.direita = inserir(n.direita, r);
        return n;
    }

    public boolean pesquisar(String chave, StringBuilder caminho) {
        return pesquisar(raiz, chave, caminho, true);
    }
    private boolean pesquisar(No n, String chave, StringBuilder caminho, boolean ehRaiz) {
        Main.comparacoes++;
        if (n == null) return false;
        if (ehRaiz) caminho.append("raiz");
        int c = chave.compareTo(n.restaurante.getNome());
        if (c == 0) return true;
        if (c < 0) { caminho.append(" esq"); return pesquisar(n.esquerda, chave, caminho, false); }
        else       { caminho.append(" dir"); return pesquisar(n.direita, chave, caminho, false); }
    }

    public void emOrdem() { emOrdem(raiz); }
    private void emOrdem(No n) {
        if (n == null) return;
        emOrdem(n.esquerda);
        System.out.println(n.restaurante.formatar());
        emOrdem(n.direita);
    }
}

public class Main {
    static long comparacoes = 0;
    static final String MATRICULA = "865115";

    public static void main(String[] args) throws IOException {
        ColecaoRestaurantes col = ColecaoRestaurantes.lerCsv();
        ArvoreBinaria arv = new ArvoreBinaria();
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String l;
        while ((l = br.readLine()) != null) {
            l = l.trim();
            if (l.equals("-1")) break;
            if (l.isEmpty()) continue;
            Restaurante r = col.buscarPorId(Integer.parseInt(l));
            if (r != null) arv.inserir(r);
        }
        long t0 = System.nanoTime();
        while ((l = br.readLine()) != null) {
            l = l.trim();
            if (l.equals("FIM")) break;
            if (l.isEmpty()) continue;
            StringBuilder caminho = new StringBuilder();
            boolean achou = arv.pesquisar(l, caminho);
            System.out.println(caminho.toString() + " " + (achou ? "SIM" : "NAO"));
        }
        long t1 = System.nanoTime();
        arv.emOrdem();
        double tempo = (t1 - t0) / 1e9;
        try (PrintWriter pw = new PrintWriter(new FileWriter(MATRICULA + "_arvore_binaria.txt"))) {
            pw.printf(Locale.US, "%s\t%d\t%.6f%n", MATRICULA, comparacoes, tempo);
        }
    }
}

