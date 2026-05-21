/*
 * Exercicio 11 - Lista Sequencial (Java)
 * Le restaurantes do CSV, insere em uma lista sequencial e executa
 * comandos de inserir/remover no inicio, fim ou posicao especifica.
 */
import java.util.*;

/* Classe que representa um horario (hora:minuto) */
class Hora {
    private int hora;
    private int minuto;


    private Hora(int hora, int minuto){

        this.hora = hora;
        this.minuto = minuto;

    }


    public int getHora(){return hora;}
    public int getMinuto(){return minuto;}

    /* Converte string "HH:MM" em objeto Hora usando split */
    public static Hora parseHora(String s) {

     String[] partes = s.split(":");
     int hora = Integer.parseInt(partes[0]);
     int minuto = Integer.parseInt(partes[1]);

     return new Hora(hora,minuto);

   }
       
    /* Retorna hora formatada como "HH:MM" */
    public String formatar(){
        return String.format("%02d:%02d",hora,minuto);
    }
}


/* Classe que representa uma data (ano-mes-dia) */
class Data {
    private int ano;
    private int mes;
    private int dia;

    private Data(int ano, int mes, int dia) {
        this.ano = ano;
        this.mes = mes;
        this.dia = dia;
    }

    public int getAno() { return ano; }
    public int getMes() { return mes; }
    public int getDia() { return dia; }

    /* Converte string "AAAA-MM-DD" em objeto Data usando split */
    public static Data parseData(String s) {
        String[] partes = s.split("-");
        int ano = Integer.parseInt(partes[0]);
        int mes = Integer.parseInt(partes[1]);
        int dia = Integer.parseInt(partes[2]);
        return new Data(ano, mes, dia);
    }

    /* Retorna data formatada como "DD/MM/AAAA" */
    public String formatar() {
        return String.format("%02d/%02d/%04d", dia, mes, ano);
    }
}


/* Classe que representa um restaurante com todos os seus atributos */
class Restaurante {
    private int id;
    private String nome;
    private String cidade;
    private int capacidade;
    private double avaliacao;
    private String[] tiposCozinha;
    private int faixaPreco;
    private Hora horarioAbertura;
    private Hora horarioFechamento;
    private Data dataAbertura;
    private boolean aberto;

    private Restaurante(int id, String nome, String cidade, int capacidade,
                        double avaliacao, String[] tiposCozinha, int faixaPreco,
                        Hora horarioAbertura, Hora horarioFechamento,
                        Data dataAbertura, boolean aberto) {
        this.id = id;
        this.nome = nome;
        this.cidade = cidade;
        this.capacidade = capacidade;
        this.avaliacao = avaliacao;
        this.tiposCozinha = tiposCozinha;
        this.faixaPreco = faixaPreco;
        this.horarioAbertura = horarioAbertura;
        this.horarioFechamento = horarioFechamento;
        this.dataAbertura = dataAbertura;
        this.aberto = aberto;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getCidade() { return cidade; }
    public int getCapacidade() { return capacidade; }
    public double getAvaliacao() { return avaliacao; }
    public String[] getTiposCozinha() { return tiposCozinha; }
    public int getFaixaPreco() { return faixaPreco; }
    public Hora getHorarioAbertura() { return horarioAbertura; }
    public Hora getHorarioFechamento() { return horarioFechamento; }
    public Data getDataAbertura() { return dataAbertura; }
    public boolean getAberto() { return aberto; }

    /* Converte uma linha CSV em objeto Restaurante, separando campos por virgula */
    public static Restaurante parseRestaurante(String s) {
        String[] partes = s.split(",");

        int id = Integer.parseInt(partes[0]);
        String nome = partes[1];
        String cidade = partes[2];
        int capacidade = Integer.parseInt(partes[3]);
        double avaliacao = Double.parseDouble(partes[4]);
        String[] tiposCozinha = partes[5].split(";");
        int faixaPreco = partes[6].length();
        String[] horarios = partes[7].split("-");
        Hora horarioAbertura = Hora.parseHora(horarios[0]);
        Hora horarioFechamento = Hora.parseHora(horarios[1]);
        Data dataAbertura = Data.parseData(partes[8]);
        boolean aberto = Boolean.parseBoolean(partes[9]);

        return new Restaurante(id, nome, cidade, capacidade, avaliacao,
                               tiposCozinha, faixaPreco, horarioAbertura,
                               horarioFechamento, dataAbertura, aberto);
    }

    /* Retorna string formatada com todos os dados do restaurante */
    public String formatar() {
        String cozinhas = "[" + String.join(",", tiposCozinha) + "]";
        String preco = "$".repeat(faixaPreco);

        return String.format("[%d ## %s ## %s ## %d ## %.1f ## %s ## %s ## %s-%s ## %s ## %s]",
                id, nome, cidade, capacidade, avaliacao,
                cozinhas, preco,
                horarioAbertura.formatar(), horarioFechamento.formatar(),
                dataAbertura.formatar(), aberto);
    }
}

/* Classe que gerencia um array de restaurantes lidos do CSV */
class ColecaoRestaurantes {
    private int tamanho;
    private Restaurante[] restaurantes;

    public ColecaoRestaurantes() {
        this.tamanho = 0;
        this.restaurantes = new Restaurante[1000];
    }

    public int getTamanho() { return tamanho; }
    public Restaurante[] getRestaurantes() { return restaurantes; }

    /* Le o arquivo CSV linha a linha, converte cada linha em Restaurante e armazena no array */
    public void lerCsv(String path) throws Exception {
        java.util.Scanner sc = new java.util.Scanner(new java.io.File(path));
        sc.nextLine(); 
        while (sc.hasNextLine()) {
            restaurantes[tamanho] = Restaurante.parseRestaurante(sc.nextLine());
            tamanho++;
        }
        sc.close();
    }

    public static ColecaoRestaurantes lerCsv() throws Exception {
        ColecaoRestaurantes colecao = new ColecaoRestaurantes();
        colecao.lerCsv("/tmp/restaurantes.csv");
        return colecao;
    }
}

/* Classe Lista Sequencial: armazena restaurantes em array com operacoes de insercao/remocao */
class Lista {
    private Restaurante[] lista;
    private int tamanho;

    public Lista(int capacidade) {
        this.lista = new Restaurante[capacidade];
        this.tamanho = 0;
    }

    public int getTamanho() { return tamanho; }

    /* Insere restaurante no inicio, deslocando os demais para a direita */
    public void inserirInicio(Restaurante restaurante) {
        for (int i = tamanho; i > 0; i--) lista[i] = lista[i - 1];
        lista[0] = restaurante;
        tamanho++;
    }

    /* Insere restaurante em posicao especifica, deslocando os demais */
    public void inserir(Restaurante restaurante, int posicao) {
        for (int i = tamanho; i > posicao; i--) lista[i] = lista[i - 1];
        lista[posicao] = restaurante;
        tamanho++;
    }

    /* Insere restaurante no fim do array */
    public void inserirFim(Restaurante restaurante) {
        lista[tamanho++] = restaurante;
    }

    /* Remove e retorna o primeiro elemento, deslocando os demais para a esquerda */
    public Restaurante removerInicio() {
        Restaurante r = lista[0];
        for (int i = 0; i < tamanho - 1; i++) lista[i] = lista[i + 1];
        tamanho--;
        return r;
    }

    /* Remove e retorna elemento de posicao especifica, deslocando os demais */
    public Restaurante remover(int posicao) {
        Restaurante r = lista[posicao];
        for (int i = posicao; i < tamanho - 1; i++) lista[i] = lista[i + 1];
        tamanho--;
        return r;
    }

    /* Remove e retorna o ultimo elemento */
    public Restaurante removerFim() {
        return lista[--tamanho];
    }

    public void mostrar() {
        for (int i = 0; i < tamanho; i++) {
            System.out.println(lista[i].formatar());
        }
    }
}

/* Main: le IDs, insere na lista e executa comandos II, I*, IF, RI, R*, RF */
class exercicio11 {
    public static void main(String[] args) throws Exception {
        ColecaoRestaurantes colecao = ColecaoRestaurantes.lerCsv();

        Scanner sc = new Scanner(System.in);
        Lista lista = new Lista(2000);

        // primeira parte: lê ids e insere no fim da lista
        int id = sc.nextInt();
        while (id != -1) {
            for (int i = 0; i < colecao.getTamanho(); i++) {
                if (colecao.getRestaurantes()[i].getId() == id) {
                    lista.inserirFim(colecao.getRestaurantes()[i]);
                    break;
                }
            }
            id = sc.nextInt();
        }

        // segunda parte: lê comandos
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            String cmd = sc.next();
            if (cmd.equals("II")) {
                int idInserir = sc.nextInt();
                for (int j = 0; j < colecao.getTamanho(); j++) {
                    if (colecao.getRestaurantes()[j].getId() == idInserir) {
                        lista.inserirInicio(colecao.getRestaurantes()[j]);
                        break;
                    }
                }
            } else if (cmd.equals("I*")) {
                int posicao = sc.nextInt();
                int idInserir = sc.nextInt();
                for (int j = 0; j < colecao.getTamanho(); j++) {
                    if (colecao.getRestaurantes()[j].getId() == idInserir) {
                        lista.inserir(colecao.getRestaurantes()[j], posicao);
                        break;
                    }
                }
            } else if (cmd.equals("IF")) {
                int idInserir = sc.nextInt();
                for (int j = 0; j < colecao.getTamanho(); j++) {
                    if (colecao.getRestaurantes()[j].getId() == idInserir) {
                        lista.inserirFim(colecao.getRestaurantes()[j]);
                        break;
                    }
                }
            } else if (cmd.equals("RI")) {
                Restaurante r = lista.removerInicio();
                System.out.println("(R)" + r.getNome());
            } else if (cmd.equals("R*")) {
                int posicao = sc.nextInt();
                Restaurante r = lista.remover(posicao);
                System.out.println("(R)" + r.getNome());
            } else if (cmd.equals("RF")) {
                Restaurante r = lista.removerFim();
                System.out.println("(R)" + r.getNome());
            }
        }

        lista.mostrar();
        sc.close();
    }
}