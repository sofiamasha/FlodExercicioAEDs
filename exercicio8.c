/*
 * Exercicio 8 - Ordenacao por Quicksort (C)
 * Le restaurantes do CSV, filtra por IDs e ordena por avaliacao
 * (desempate por nome) usando Quicksort.
 */
#include <stdio.h>
#include <stdlib.h>
#include <string.h>

/* Struct que representa um horario (hora:minuto) */
typedef struct {
    int hora;
    int minuto;
} Hora;

/* Converte string "HH:MM" em struct Hora usando sscanf */
Hora parse_hora(char* s) {
    Hora h;
    sscanf(s, "%d:%d", &h.hora, &h.minuto);
    return h;
}

/* Formata hora como "HH:MM" no buffer */
void formatar_hora(Hora* hora, char* buffer) {
    sprintf(buffer, "%02d:%02d", hora->hora, hora->minuto);
}

/* Struct que representa uma data (ano-mes-dia) */
typedef struct {
    int ano;
    int mes;
    int dia;
} Data;

/* Converte string "AAAA-MM-DD" em struct Data usando sscanf */
Data parse_data(char* s) {
    Data d;
    sscanf(s, "%d-%d-%d", &d.ano, &d.mes, &d.dia);
    return d;
}

/* Formata data como "DD/MM/AAAA" no buffer */
void formatar_data(Data* data, char* buffer) {
    sprintf(buffer, "%02d/%02d/%04d", data->dia, data->mes, data->ano);
}

/* Struct que representa um restaurante com todos os seus atributos */
typedef struct {
    int id;
    char nome[100];
    char cidade[100];
    int capacidade;
    double avaliacao;
    char tipos_cozinha[10][50];
    int num_tipos;
    int faixa_preco;
    Hora horario_abertura;
    Hora horario_fechamento;
    Data data_abertura;
    int aberto;
} Restaurante;

/* Converte uma linha CSV em struct Restaurante, extraindo cada campo com sscanf e strtok */
Restaurante* parse_restaurante(char* s) {
    Restaurante* r = (Restaurante*) malloc(sizeof(Restaurante));
    
    char tipos_str[200];
    char data_str[20];
    char aberto_str[10];

    sscanf(s, "%*d,%*[^,],%*[^,],%*d,%*lf,%199[^,]", tipos_str);

    r->num_tipos = 0;
    char* token = strtok(tipos_str, ";");
    while (token != NULL) {
        strcpy(r->tipos_cozinha[r->num_tipos], token);
        r->num_tipos++;
        token = strtok(NULL, ";");
    }

    char faixa_str[10];
    sscanf(s, "%*d,%*[^,],%*[^,],%*d,%*lf,%*[^,],%9[^,]", faixa_str);
    r->faixa_preco = strlen(faixa_str);

    char horario_str[20];
    sscanf(s, "%*d,%*[^,],%*[^,],%*d,%*lf,%*[^,],%*[^,],%19[^,]", horario_str);
    char hora_ab[10], hora_fe[10];
    sscanf(horario_str, "%9[^-]-%9s", hora_ab, hora_fe);
    r->horario_abertura = parse_hora(hora_ab);
    r->horario_fechamento = parse_hora(hora_fe);

    sscanf(s, "%*d,%*[^,],%*[^,],%*d,%*lf,%*[^,],%*[^,],%*[^,],%19[^,]", data_str);
    r->data_abertura = parse_data(data_str);

    sscanf(s, "%*d,%*[^,],%*[^,],%*d,%*lf,%*[^,],%*[^,],%*[^,],%*[^,],%9s", aberto_str);
    r->aberto = strcmp(aberto_str, "true") == 0 ? 1 : 0;

    sscanf(s, "%d,%99[^,],%99[^,],%d,%lf",
        &r->id, r->nome, r->cidade, &r->capacidade, &r->avaliacao);

    return r;
}

/* Formata todos os dados do restaurante em uma string legivel */
void formatar_restaurante(Restaurante* r, char* buffer) {
    char cozinhas[200] = "[";
    for (int i = 0; i < r->num_tipos; i++) {
        strcat(cozinhas, r->tipos_cozinha[i]);
        if (i < r->num_tipos - 1) strcat(cozinhas, ",");
    }
    strcat(cozinhas, "]");

    char preco[10] = "";
    for (int i = 0; i < r->faixa_preco; i++) strcat(preco, "$");

    char hab[10], hfe[10], dab[15];
    formatar_hora(&r->horario_abertura, hab);
    formatar_hora(&r->horario_fechamento, hfe);
    formatar_data(&r->data_abertura, dab);

    sprintf(buffer, "[%d ## %s ## %s ## %d ## %.1f ## %s ## %s ## %s-%s ## %s ## %s]",
        r->id, r->nome, r->cidade, r->capacidade, r->avaliacao,
        cozinhas, preco, hab, hfe, dab,
        r->aberto ? "true" : "false"
    );
}

/* Struct que gerencia um array de ponteiros para restaurantes */
typedef struct {
    int tamanho;
    Restaurante* restaurantes[1000];
} Colecao_Restaurantes;

/* Le o CSV linha a linha, converte cada linha em Restaurante e armazena no array */
void ler_csv_colecao(Colecao_Restaurantes* colecao, char* path) {
    FILE* file = fopen(path, "r");
    char linha[1000];
    fgets(linha, sizeof(linha), file);
    colecao->tamanho = 0;
    while (fgets(linha, sizeof(linha), file) != NULL) {
        linha[strcspn(linha, "\n")] = 0;
        colecao->restaurantes[colecao->tamanho] = parse_restaurante(linha);
        colecao->tamanho++;
    }
    fclose(file);
}

Colecao_Restaurantes* ler_csv() {
    Colecao_Restaurantes* colecao = (Colecao_Restaurantes*) malloc(sizeof(Colecao_Restaurantes));
    ler_csv_colecao(colecao, "/tmp/restaurantes.csv");
    return colecao;
}

/* Compara dois restaurantes: primeiro por avaliacao, depois por nome como desempate */
int comparar(Restaurante* a, Restaurante* b) {
    if (a->avaliacao < b->avaliacao) return -1;
    if (a->avaliacao > b->avaliacao) return 1;
    return strcmp(a->nome, b->nome);
}

/* Particiona o array usando o ultimo elemento como pivo, colocando menores a esquerda */
int particionar(Restaurante** arr, int inicio, int fim) {
    Restaurante* pivo = arr[fim];
    int i = inicio - 1;
    for (int j = inicio; j < fim; j++) {
        if (comparar(arr[j], pivo) <= 0) {
            i++;
            Restaurante* temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
    }
    Restaurante* temp = arr[i + 1];
    arr[i + 1] = arr[fim];
    arr[fim] = temp;
    return i + 1;
}

/* Quicksort: particiona o array pelo pivo e ordena recursivamente cada metade */
void quicksort(Restaurante** arr, int inicio, int fim) {
    if (inicio < fim) {
        int pivo = particionar(arr, inicio, fim);
        quicksort(arr, inicio, pivo - 1);
        quicksort(arr, pivo + 1, fim);
    }
}

/* Main: le IDs, filtra restaurantes e ordena por avaliacao (desempate nome) com Quicksort */
int main() {
    Colecao_Restaurantes* colecao = ler_csv();

    int id;
    int ids[1000];
    int n = 0;

    scanf("%d", &id);
    while (id != -1) {
        ids[n++] = id;
        scanf("%d", &id);
    }

    Restaurante* arr[1000];
    int tamanho = 0;
    for (int i = 0; i < n; i++) {
        for (int j = 0; j < colecao->tamanho; j++) {
            if (colecao->restaurantes[j]->id == ids[i]) {
                arr[tamanho++] = colecao->restaurantes[j];
                break;
            }
        }
    }

    quicksort(arr, 0, tamanho - 1);

    for (int i = 0; i < tamanho; i++) {
        char buffer[1000];
        formatar_restaurante(arr[i], buffer);
        printf("%s\n", buffer);
    }

    return 0;
}