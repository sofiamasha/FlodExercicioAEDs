#include <stdio.h>
#include <stdlib.h>
#include <string.h>

// tira o \n do final
void limpar(char* s) {
    int i = 0;
    while (s[i] != '\0') {
        if (s[i] == '\n') {
            s[i] = '\0';
        }
        i++;
    }
}

// hora
typedef struct {
    int h;
    int m;
} Hora;

Hora lerhora(char* s) {
    Hora x;
    sscanf(s, "%d:%d", &x.h, &x.m);
    return x;
}

// data
typedef struct {
    int d;
    int m;
    int a;
} Data;

Data lerdata(char* s) {
    Data x;
    sscanf(s, "%d-%d-%d", &x.a, &x.m, &x.d);
    return x;
}

// restaurante
typedef struct {
    int id;
    char nome[100];
    char cidade[100];
    int cap;
    double ava;

    char cozinha[10][50];
    int qtd;

    int preco;

    Hora abre;
    Hora fecha;

    Data data;

    int aberto;
} Restaurante;

// ler linha do csv 
Restaurante* lerresto(char* linha) {
    Restaurante* r = (Restaurante*) malloc(sizeof(Restaurante));

    char partes[10][200];
    int campo = 0;
    int i = 0, j = 0;

    // separa por virgula
    while (linha[i] != '\0') {

        if (linha[i] == ',') {
            partes[campo][j] = '\0';
            campo++;
            j = 0;
        } else {
            partes[campo][j] = linha[i];
            j++;
        }
        i++;
    }
    partes[campo][j] = '\0';

    // id
    sscanf(partes[0], "%d", &r->id);

    // nome e cidade
    strcpy(r->nome, partes[1]);
    strcpy(r->cidade, partes[2]);

    // capacidade e nota
    sscanf(partes[3], "%d", &r->cap);
    sscanf(partes[4], "%lf", &r->ava);

    // separa as cozinhas
    r->qtd = 0;
    i = 0; j = 0;

    while (partes[5][i] != '\0') {
        if (partes[5][i] == ';') {
            r->cozinha[r->qtd][j] = '\0';
            r->qtd++;
            j = 0;
        } else {
            r->cozinha[r->qtd][j++] = partes[5][i];
        }
        i++;
    }
    r->cozinha[r->qtd][j] = '\0';
    r->qtd++;

    // preco
    r->preco = strlen(partes[6]);

    // horario
    char h1[10], h2[10];
    i = 0; j = 0;

    while (partes[7][i] != '-') {
        h1[j++] = partes[7][i++];
    }
    h1[j] = '\0';

    i++; j = 0;

    while (partes[7][i] != '\0') {
        h2[j++] = partes[7][i++];
    }
    h2[j] = '\0';

    r->abre = lerhora(h1);
    r->fecha = lerhora(h2);

    // data
    r->data = lerdata(partes[8]);

    // aberto
    if (strcmp(partes[9], "true") == 0) {
        r->aberto = 1;
    } else {
        r->aberto = 0;
    }

    return r;
}

void mostrar(Restaurante* r) {

    printf("[%d ## %s ## %s ## %d ## %.1lf ## [",
           r->id, r->nome, r->cidade, r->cap, r->ava);

    for (int i = 0; i < r->qtd; i++) {
        printf("%s", r->cozinha[i]);
        if (i < r->qtd - 1) {
            printf(",");
        }
    }

    printf("] ## ");

    for (int i = 0; i < r->preco; i++) {
        printf("$");
    }

    printf(" ## %02d:%02d-%02d:%02d ## %02d/%02d/%04d ## ",
        r->abre.h, r->abre.m,
        r->fecha.h, r->fecha.m,
        r->data.d, r->data.m, r->data.a);

    if (r->aberto == 1) {
        printf("true");
    } else {
        printf("false");
    }

    printf("]\n");
}

// comparar avaliacao + nome
int comparar(Restaurante* a, Restaurante* b) {
    if (a->ava < b->ava) {
        return -1;
    }
    if (a->ava > b->ava) {
        return 1;
    }
    return strcmp(a->nome, b->nome);
}

// divsao quicksort
int dividir(Restaurante** v, int ini, int fim) {

    Restaurante* pivo = v[fim];
    int i = ini - 1;

    for (int j = ini; j < fim; j++) {
        if (comparar(v[j], pivo) <= 0) {
            i++;

            Restaurante* temp = v[i];
            v[i] = v[j];
            v[j] = temp;
        }
    }

    Restaurante* temp = v[i + 1];
    v[i + 1] = v[fim];
    v[fim] = temp;

    return i + 1;
}

// quicksort
void quick(Restaurante** v, int ini, int fim) {
    if (ini < fim) {
        int p = dividir(v, ini, fim);
        quick(v, ini, p - 1);
        quick(v, p + 1, fim);
    }
}

int main() {

    FILE* f = fopen("/tmp/restaurantes.csv", "r");

    char linha[1000];

    Restaurante* lista[1000];
    int n = 0;

    fgets(linha, sizeof(linha), f);

    while (fgets(linha, sizeof(linha), f)) {
        limpar(linha);
        lista[n++] = lerresto(linha);
    }

    fclose(f);

    int ids[1000];
    int qtd = 0;
    int x;

    scanf("%d", &x);

    while (x != -1) {
        ids[qtd++] = x;
        scanf("%d", &x);
    }

    Restaurante* arr[1000];
    int t = 0;

    // filtrar ids
    for (int i = 0; i < qtd; i++) {
        for (int j = 0; j < n; j++) {
            if (lista[j]->id == ids[i]) {
                arr[t++] = lista[j];
                break;
            }
        }
    }

    quick(arr, 0, t - 1);

    for (int i = 0; i < t; i++) {
        mostrar(arr[i]);
    }

    return 0;
}