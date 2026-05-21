/*
 * TP03 - AEDS II - PUC Minas
 * Aluno: matricula 865115
 * Questao 05 - Lista Encadeada com Alocacao Flexivel (C). Suporta os comandos II, IF, I*<pos>, RI, RF, R*<pos>, imprimindo (R) <nome> a cada remocao e o conteudo final da lista.
 */
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <stdbool.h>

#define MAX_REG 2000
#define MAX_LINHA 1024
#define MAX_TIPOS 10

typedef struct { int ano, mes, dia; } Data;
typedef struct { int hora, minuto; } Hora;
typedef struct {
    int id; char nome[128], cidade[128];
    int capacidade; double avaliacao;
    char tipos_cozinha[MAX_TIPOS][64]; int n_tipos_cozinha;
    int faixa_preco; Hora horario_abertura, horario_fechamento;
    Data data_abertura; bool aberto;
} Restaurante;
typedef struct { int tamanho; Restaurante* restaurantes[MAX_REG]; } ColecaoRestaurantes;

Data parse_data(char* s){Data d;sscanf(s,"%d-%d-%d",&d.ano,&d.mes,&d.dia);return d;}
void formatar_data(Data*d,char*b){sprintf(b,"%02d/%02d/%04d",d->dia,d->mes,d->ano);}
Hora parse_hora(char*s){Hora h;sscanf(s,"%d:%d",&h.hora,&h.minuto);return h;}
void formatar_hora(Hora*h,char*b){sprintf(b,"%02d:%02d",h->hora,h->minuto);}

Restaurante* parse_restaurante(char* s) {
    Restaurante* r = calloc(1, sizeof(Restaurante));
    char buf[MAX_LINHA]; strcpy(buf,s);
    char* t = strtok(buf,","); r->id = atoi(t);
    t = strtok(NULL,","); strcpy(r->nome,t);
    t = strtok(NULL,","); strcpy(r->cidade,t);
    t = strtok(NULL,","); r->capacidade = atoi(t);
    t = strtok(NULL,","); r->avaliacao = atof(t);
    t = strtok(NULL,","); char tc[256]; strcpy(tc,t); /* split adiado */
    t = strtok(NULL,","); r->faixa_preco = (int)strlen(t);
    t = strtok(NULL,","); char* d=strchr(t,'-'); *d='\0';
    r->horario_abertura = parse_hora(t); r->horario_fechamento = parse_hora(d+1);
    t = strtok(NULL,","); r->data_abertura = parse_data(t);
    t = strtok(NULL,",\n\r"); r->aberto = (strcmp(t,"true")==0);
    char* t2 = strtok(tc,";"); r->n_tipos_cozinha=0;
    while(t2 && r->n_tipos_cozinha<MAX_TIPOS){strcpy(r->tipos_cozinha[r->n_tipos_cozinha++],t2); t2=strtok(NULL,";");}
    return r;
}
void formatar_restaurante(Restaurante* r, char* b) {
    char tc[512]="["; for(int i=0;i<r->n_tipos_cozinha;i++){if(i>0)strcat(tc,","); strcat(tc,r->tipos_cozinha[i]);} strcat(tc,"]");
    char dol[8]=""; for(int i=0;i<r->faixa_preco;i++) strcat(dol,"$");
    char ha[8],hf[8],da[16];
    formatar_hora(&r->horario_abertura,ha); formatar_hora(&r->horario_fechamento,hf); formatar_data(&r->data_abertura,da);
    sprintf(b,"[%d ## %s ## %s ## %d ## %.1f ## %s ## %s ## %s-%s ## %s ## %s]",
        r->id,r->nome,r->cidade,r->capacidade,r->avaliacao,tc,dol,ha,hf,da,r->aberto?"true":"false");
}
void ler_csv_colecao(ColecaoRestaurantes* c, char* path) {
    FILE* f = fopen(path,"r"); if(!f){fprintf(stderr,"Erro %s\n",path);exit(1);}
    char l[MAX_LINHA]; int first=1; c->tamanho=0;
    while(fgets(l,MAX_LINHA,f)){
        if(l[0]=='\n'||l[0]=='\r') continue;
        if(first){first=0; if(l[0]<'0'||l[0]>'9') continue;}
        l[strcspn(l,"\r\n")]='\0';
        c->restaurantes[c->tamanho++] = parse_restaurante(l);
    } fclose(f);
}
ColecaoRestaurantes* ler_csv(){ ColecaoRestaurantes* c=calloc(1,sizeof(*c)); ler_csv_colecao(c,"/tmp/restaurantes.csv"); return c; }
Restaurante* buscar_por_id(ColecaoRestaurantes* c,int id){for(int i=0;i<c->tamanho;i++)if(c->restaurantes[i]->id==id)return c->restaurantes[i]; return NULL;}

/* ===== Lista simplesmente encadeada ===== */
typedef struct No {
    Restaurante* restaurante;
    struct No* proximo;
} No;
typedef struct {
    No* primeiro;
    No* ultimo;
    int tamanho;
} Lista;

Lista* lista_nova() {
    Lista* l = calloc(1, sizeof(Lista));
    l->primeiro = calloc(1, sizeof(No)); // descritor
    l->ultimo = l->primeiro;
    l->tamanho = 0;
    return l;
}

void inserir_inicio(Lista* l, Restaurante* r) {
    No* n = calloc(1, sizeof(No));
    n->restaurante = r;
    n->proximo = l->primeiro->proximo;
    l->primeiro->proximo = n;
    if (l->ultimo == l->primeiro) l->ultimo = n;
    l->tamanho++;
}

void inserir_fim(Lista* l, Restaurante* r) {
    No* n = calloc(1, sizeof(No));
    n->restaurante = r; n->proximo = NULL;
    l->ultimo->proximo = n;
    l->ultimo = n;
    l->tamanho++;
}

void inserir(Lista* l, Restaurante* r, int pos) {
    if (pos <= 0) { inserir_inicio(l, r); return; }
    if (pos >= l->tamanho) { inserir_fim(l, r); return; }
    No* ant = l->primeiro;
    for (int i = 0; i < pos; i++) ant = ant->proximo;
    No* n = calloc(1, sizeof(No));
    n->restaurante = r; n->proximo = ant->proximo;
    ant->proximo = n;
    l->tamanho++;
}

Restaurante* remover_inicio(Lista* l) {
    if (l->tamanho == 0) return NULL;
    No* alvo = l->primeiro->proximo;
    Restaurante* r = alvo->restaurante;
    l->primeiro->proximo = alvo->proximo;
    if (l->ultimo == alvo) l->ultimo = l->primeiro;
    free(alvo); l->tamanho--;
    return r;
}

Restaurante* remover_fim(Lista* l) {
    if (l->tamanho == 0) return NULL;
    No* ant = l->primeiro;
    while (ant->proximo != l->ultimo) ant = ant->proximo;
    Restaurante* r = l->ultimo->restaurante;
    free(l->ultimo);
    ant->proximo = NULL; l->ultimo = ant;
    l->tamanho--;
    return r;
}

Restaurante* remover(Lista* l, int pos) {
    if (pos <= 0) return remover_inicio(l);
    if (pos >= l->tamanho - 1) return remover_fim(l);
    No* ant = l->primeiro;
    for (int i = 0; i < pos; i++) ant = ant->proximo;
    No* alvo = ant->proximo;
    Restaurante* r = alvo->restaurante;
    ant->proximo = alvo->proximo;
    free(alvo); l->tamanho--;
    return r;
}

void mostrar_lista(Lista* l) {
    char b[1024];
    for (No* n = l->primeiro->proximo; n != NULL; n = n->proximo) {
        formatar_restaurante(n->restaurante, b);
        printf("%s\n", b);
    }
}

int main() {
    ColecaoRestaurantes* col = ler_csv();
    Lista* lista = lista_nova();

    char linha[64];
    while (fgets(linha, sizeof(linha), stdin)) {
        linha[strcspn(linha,"\r\n")]='\0';
        if (!strcmp(linha,"-1")) break;
        if (linha[0]=='\0') continue;
        Restaurante* r = buscar_por_id(col, atoi(linha));
        if (r) inserir_fim(lista, r);
    }

    int n;
    if (fscanf(stdin, "%d ", &n) != 1) n = 0;
    char comando[64];
    for (int k = 0; k < n; k++) {
        if (!fgets(comando, sizeof(comando), stdin)) break;
        comando[strcspn(comando,"\r\n")]='\0';
        if (strncmp(comando,"II ",3)==0) {
            int id = atoi(comando+3);
            inserir_inicio(lista, buscar_por_id(col, id));
        } else if (strncmp(comando,"IF ",3)==0) {
            int id = atoi(comando+3);
            inserir_fim(lista, buscar_por_id(col, id));
        } else if (strncmp(comando,"I* ",3)==0) {
            int pos, id;
            sscanf(comando+3, "%d %d", &pos, &id);
            inserir(lista, buscar_por_id(col, id), pos);
        } else if (!strcmp(comando,"RI")) {
            Restaurante* r = remover_inicio(lista);
            if (r) printf("(R)%s\n", r->nome);
        } else if (!strcmp(comando,"RF")) {
            Restaurante* r = remover_fim(lista);
            if (r) printf("(R)%s\n", r->nome);
        } else if (strncmp(comando,"R* ",3)==0) {
            int pos = atoi(comando+3);
            Restaurante* r = remover(lista, pos);
            if (r) printf("(R)%s\n", r->nome);
        }
    }

    mostrar_lista(lista);
    return 0;
}

