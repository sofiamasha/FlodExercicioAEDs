/*
 * Exercicio 9 - Ordenacao por Heapsort (Java)
 * Le restaurantes do CSV, filtra por IDs e ordena por data de abertura
 * (desempate por nome) usando Heapsort.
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

 
class exercicio1 {
    public static void main(String[] args) throws Exception {
    ColecaoRestaurantes colecao = ColecaoRestaurantes.lerCsv();

        Scanner sc = new Scanner(System.in);
        int id = sc.nextInt();

        while (id != -1) {
            
            for (int i = 0; i < colecao.getTamanho(); i++) {
                if (colecao.getRestaurantes()[i].getId() == id) {
                    System.out.println(colecao.getRestaurantes()[i].formatar());
                    break;
                }
            }
            id = sc.nextInt();
        }

        sc.close();
    }
}

/* Main: le IDs, filtra restaurantes e ordena por data de abertura (desempate nome) com Heapsort */
class exercicio9 {

    /* Compara dois restaurantes por data (ano, mes, dia) e desempata por nome */
    static int comparar(Restaurante a, Restaurante b) {
        int cmp = 0;
        Data da = a.getDataAbertura();
        Data db = b.getDataAbertura();

        if (da.getAno() != db.getAno()) cmp = da.getAno() - db.getAno();
        else if (da.getMes() != db.getMes()) cmp = da.getMes() - db.getMes();
        else cmp = da.getDia() - db.getDia();

        if (cmp == 0) cmp = a.getNome().compareTo(b.getNome());
        return cmp;
    }

    /* Heapify: garante a propriedade do heap maximo comparando pai com filhos e trocando se necessario */
    static void heapify(Restaurante[] arr, int n, int i) {
        int maior = i;
        int esq = 2 * i + 1;
        int dir = 2 * i + 2;

        if (esq < n && comparar(arr[esq], arr[maior]) > 0) maior = esq;
        if (dir < n && comparar(arr[dir], arr[maior]) > 0) maior = dir;

        if (maior != i) {
            Restaurante temp = arr[i];
            arr[i] = arr[maior];
            arr[maior] = temp;
            heapify(arr, n, maior);
        }
    }

    /* Heapsort: constroi um heap maximo e extrai o maior elemento repetidamente */
    static void heapsort(Restaurante[] arr, int n) {
        for (int i = n / 2 - 1; i >= 0; i--) heapify(arr, n, i);
        for (int i = n - 1; i > 0; i--) {
            Restaurante temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;
            heapify(arr, i, 0);
        }
    }

    public static void main(String[] args) throws Exception {
        ColecaoRestaurantes colecao = ColecaoRestaurantes.lerCsv();

        Scanner sc = new Scanner(System.in);
        int id;
        int[] ids = new int[1000];
        int n = 0;

        id = sc.nextInt();
        while (id != -1) {
            ids[n++] = id;
            id = sc.nextInt();
        }

        Restaurante[] arr = new Restaurante[n];
        int tamanho = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < colecao.getTamanho(); j++) {
                if (colecao.getRestaurantes()[j].getId() == ids[i]) {
                    arr[tamanho++] = colecao.getRestaurantes()[j];
                    break;
                }
            }
        }

        heapsort(arr, tamanho);

        for (int i = 0; i < tamanho; i++) {
            System.out.println(arr[i].formatar());
        }

        sc.close();
    }
}