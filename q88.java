/*
 * TP03 - AEDS II - PUC Minas
 * Aluno: matricula 865115
 * Questao 08 - Lista Duplamente Encadeada (Java). Suporta os comandos II, IF, I*<pos>, RI, RF, R*<pos>, imprimindo (R) <nome> a cada remocao e o conteudo final da lista.
 */
import java.io.*;
import java.util.Locale;

class Data {
    private int ano,mes,dia;
    public Data(int a,int m,int d){ano=a;mes=m;dia=d;}
    public int getAno(){return ano;} public int getMes(){return mes;} public int getDia(){return dia;}
    public static Data parseData(String s){String[] p=s.split("-"); return new Data(Integer.parseInt(p[0]),Integer.parseInt(p[1]),Integer.parseInt(p[2]));}
    public String formatar(){return String.format("%02d/%02d/%04d",dia,mes,ano);}
}
class Hora {
    private int hora,minuto;
    public Hora(int h,int m){hora=h;minuto=m;}
    public int getHora(){return hora;} public int getMinuto(){return minuto;}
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
    public Restaurante[] getRestaurantes(){return restaurantes;}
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
    private No primeiro; // descritor
    private No ultimo;
    private int tamanho;

    public ListaDupla() {
        primeiro = new No(null);
        ultimo = primeiro;
    }

    public void inserirInicio(Restaurante r) {
        No n = new No(r);
        n.anterior = primeiro;
        n.proximo = primeiro.proximo;
        if (primeiro.proximo != null) primeiro.proximo.anterior = n;
        primeiro.proximo = n;
        if (ultimo == primeiro) ultimo = n;
        tamanho++;
    }

    public void inserirFim(Restaurante r) {
        No n = new No(r);
        n.anterior = ultimo;
        ultimo.proximo = n;
        ultimo = n;
        tamanho++;
    }

    public void inserir(Restaurante r, int pos) {
        if (pos <= 0) { inserirInicio(r); return; }
        if (pos >= tamanho) { inserirFim(r); return; }
        No ant = primeiro;
        for (int i = 0; i < pos; i++) ant = ant.proximo;
        No n = new No(r);
        n.anterior = ant;
        n.proximo = ant.proximo;
        ant.proximo.anterior = n;
        ant.proximo = n;
        tamanho++;
    }

    public Restaurante removerInicio() {
        if (tamanho == 0) return null;
        No alvo = primeiro.proximo;
        primeiro.proximo = alvo.proximo;
        if (alvo.proximo != null) alvo.proximo.anterior = primeiro;
        if (ultimo == alvo) ultimo = primeiro;
        tamanho--;
        return alvo.restaurante;
    }

    public Restaurante removerFim() {
        if (tamanho == 0) return null;
        No alvo = ultimo;
        ultimo = alvo.anterior;
        ultimo.proximo = null;
        tamanho--;
        return alvo.restaurante;
    }

    public Restaurante remover(int pos) {
        if (pos <= 0) return removerInicio();
        if (pos >= tamanho - 1) return removerFim();
        No alvo = primeiro.proximo;
        for (int i = 0; i < pos; i++) alvo = alvo.proximo;
        alvo.anterior.proximo = alvo.proximo;
        alvo.proximo.anterior = alvo.anterior;
        tamanho--;
        return alvo.restaurante;
    }

    public void mostrar() {
        for (No n = primeiro.proximo; n != null; n = n.proximo)
            System.out.println(n.restaurante.formatar());
    }
}

public class Main {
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
        int n = Integer.parseInt(br.readLine().trim());
        for (int i = 0; i < n; i++) {
            String cmd = br.readLine().trim();
            if (cmd.startsWith("II ")) {
                lista.inserirInicio(col.buscarPorId(Integer.parseInt(cmd.substring(3).trim())));
            } else if (cmd.startsWith("IF ")) {
                lista.inserirFim(col.buscarPorId(Integer.parseInt(cmd.substring(3).trim())));
            } else if (cmd.startsWith("I* ")) {
                String[] p = cmd.substring(3).trim().split("\\s+");
                lista.inserir(col.buscarPorId(Integer.parseInt(p[1])), Integer.parseInt(p[0]));
            } else if (cmd.equals("RI")) {
                Restaurante r = lista.removerInicio(); if (r != null) System.out.println("(R)" + r.getNome());
            } else if (cmd.equals("RF")) {
                Restaurante r = lista.removerFim(); if (r != null) System.out.println("(R)" + r.getNome());
            } else if (cmd.startsWith("R* ")) {
                Restaurante r = lista.remover(Integer.parseInt(cmd.substring(3).trim()));
                if (r != null) System.out.println("(R)" + r.getNome());
            }
        }
        lista.mostrar();
    }
}

