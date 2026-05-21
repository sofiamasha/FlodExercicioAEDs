/*
 * Exercicio 13 - Fila Circular (Java)
 * Le restaurantes do CSV, insere em uma fila circular de capacidade 5
 * e executa comandos de enfileirar (I) e desenfileirar (R).
 * Ao inserir, imprime a media do ano de abertura dos elementos na fila.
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

/* Classe FilaCircular: fila com capacidade fixa de 5, usa array circular */
class FilaCircular {
    private Restaurante[] fila;
    private int inicio;
    private int fim;
    private int tamanho;
    private static final int CAPACIDADE = 5;

    public FilaCircular() {
        this.fila = new Restaurante[CAPACIDADE];
        this.inicio = 0;
        this.fim = 0;
        this.tamanho = 0;
    }

    public boolean cheia() { return tamanho == CAPACIDADE; }
    public boolean vazia() { return tamanho == 0; }

    /* Desenfileira: remove e retorna o elemento do inicio, avancando o ponteiro circular */
    public Restaurante desenfileirar() {
        Restaurante r = fila[inicio];
        inicio = (inicio + 1) % CAPACIDADE;
        tamanho--;
        return r;
    }

    /* Enfileira: se cheia, remove o mais antigo; insere no fim e avanca o ponteiro circular */
    public void enfileirar(Restaurante r) {
        if (cheia()) {
            Restaurante removido = desenfileirar();
            System.out.println("(R)" + removido.getNome());
        }
        fila[fim] = r;
        fim = (fim + 1) % CAPACIDADE;
        tamanho++;
    }

    /* Calcula a media arredondada do ano de abertura dos restaurantes na fila */
    public int mediaAnoAbertura() {
        int soma = 0;
        int idx = inicio;
        for (int i = 0; i < tamanho; i++) {
            soma += fila[idx].getDataAbertura().getAno();
            idx = (idx + 1) % CAPACIDADE;
        }
        return Math.round((float) soma / tamanho);
    }

    public void mostrar() {
        int idx = inicio;
        for (int i = 0; i < tamanho; i++) {
            System.out.println(fila[idx].formatar());
            idx = (idx + 1) % CAPACIDADE;
        }
    }
}

/* Main: le IDs, enfileira restaurantes e executa comandos I (enfileirar) e R (desenfileirar) */
class exercicio13 {
    public static void main(String[] args) throws Exception {
        ColecaoRestaurantes colecao = ColecaoRestaurantes.lerCsv();

        Scanner sc = new Scanner(System.in);
        FilaCircular fila = new FilaCircular();

        // primeira parte: lê ids e insere na fila
        int id = sc.nextInt();
        while (id != -1) {
            for (int i = 0; i < colecao.getTamanho(); i++) {
                if (colecao.getRestaurantes()[i].getId() == id) {
                    fila.enfileirar(colecao.getRestaurantes()[i]);
                    System.out.println("(I)" + fila.mediaAnoAbertura());
                    break;
                }
            }
            id = sc.nextInt();
        }

        // segunda parte: lê comandos
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            String cmd = sc.next();
            if (cmd.equals("I")) {
                int idInserir = sc.nextInt();
                for (int j = 0; j < colecao.getTamanho(); j++) {
                    if (colecao.getRestaurantes()[j].getId() == idInserir) {
                        fila.enfileirar(colecao.getRestaurantes()[j]);
                        System.out.println("(I)" + fila.mediaAnoAbertura());
                        break;
                    }
                }
            } else if (cmd.equals("R")) {
                Restaurante r = fila.desenfileirar();
                System.out.println("(R)" + r.getNome());
            }
        }

        fila.mostrar();
        sc.close();
    }
}