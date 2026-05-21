/*
 * TP03 - AEDS II - PUC Minas
 * Aluno: matricula 865115
 * Questao 07 - Fila Encadeada com Alocacao Flexivel (C). Suporta os comandos I <id> e R, imprimindo (R) <nome> a cada remocao e o conteudo final do primeiro para o ultimo.
 */
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <stdbool.h>

#define MAX_REG 2000
#define MAX_LINHA 1024
#define MAX_TIPOS 10

typedef struct { int ano,mes,dia; } Data;
typedef struct { int hora,minuto; } Hora;
typedef struct {
    int id; char nome[128], cidade[128];
    int capacidade; double avaliacao;
    char tipos_cozinha[MAX_TIPOS][64]; int n_tipos_cozinha;
    int faixa_preco; Hora horario_abertura, horario_fechamento;
    Data data_abertura; bool aberto;
} Restaurante;
typedef struct { int tamanho; Restaurante* restaurantes[MAX_REG]; } ColecaoRestaurantes;

Data parse_data(char*s){Data d;sscanf(s,"%d-%d-%d",&d.ano,&d.mes,&d.dia);return d;}
void formatar_data(Data*d,char*b){sprintf(b,"%02d/%02d/%04d",d->dia,d->mes,d->ano);}
Hora parse_hora(char*s){Hora h;sscanf(s,"%d:%d",&h.hora,&h.minuto);return h;}
void formatar_hora(Hora*h,char*b){sprintf(b,"%02d:%02d",h->hora,h->minuto);}

Restaurante* parse_restaurante(char* s){
    Restaurante* r=calloc(1,sizeof(*r));
    char buf[MAX_LINHA]; strcpy(buf,s);
    char* t=strtok(buf,","); r->id=atoi(t);
    t=strtok(NULL,","); strcpy(r->nome,t);
    t=strtok(NULL,","); strcpy(r->cidade,t);
    t=strtok(NULL,","); r->capacidade=atoi(t);
    t=strtok(NULL,","); r->avaliacao=atof(t);
    t=strtok(NULL,","); char tc[256]; strcpy(tc,t); /* split adiado */
    t=strtok(NULL,","); r->faixa_preco=(int)strlen(t);
    t=strtok(NULL,","); char* d=strchr(t,'-'); *d='\0';
    r->horario_abertura=parse_hora(t); r->horario_fechamento=parse_hora(d+1);
    t=strtok(NULL,","); r->data_abertura=parse_data(t);
    t=strtok(NULL,",\n\r"); r->aberto=(strcmp(t,"true")==0);
    char* t2=strtok(tc,";"); r->n_tipos_cozinha=0;
    while(t2&&r->n_tipos_cozinha<MAX_TIPOS){strcpy(r->tipos_cozinha[r->n_tipos_cozinha++],t2); t2=strtok(NULL,";");}
    return r;
}
void formatar_restaurante(Restaurante*r,char*b){
    char tc[512]="["; for(int i=0;i<r->n_tipos_cozinha;i++){if(i>0)strcat(tc,","); strcat(tc,r->tipos_cozinha[i]);} strcat(tc,"]");
    char dol[8]=""; for(int i=0;i<r->faixa_preco;i++) strcat(dol,"$");
    char ha[8],hf[8],da[16];
    formatar_hora(&r->horario_abertura,ha); formatar_hora(&r->horario_fechamento,hf); formatar_data(&r->data_abertura,da);
    sprintf(b,"[%d ## %s ## %s ## %d ## %.1f ## %s ## %s ## %s-%s ## %s ## %s]",
        r->id,r->nome,r->cidade,r->capacidade,r->avaliacao,tc,dol,ha,hf,da,r->aberto?"true":"false");
}
void ler_csv_colecao(ColecaoRestaurantes*c,char*path){
    FILE*f=fopen(path,"r"); if(!f){fprintf(stderr,"Erro %s\n",path);exit(1);}
    char l[MAX_LINHA]; int first=1; c->tamanho=0;
    while(fgets(l,MAX_LINHA,f)){
        if(l[0]=='\n'||l[0]=='\r') continue;
        if(first){first=0; if(l[0]<'0'||l[0]>'9') continue;}
        l[strcspn(l,"\r\n")]='\0';
        c->restaurantes[c->tamanho++]=parse_restaurante(l);
    } fclose(f);
}
ColecaoRestaurantes* ler_csv(){ColecaoRestaurantes*c=calloc(1,sizeof(*c)); ler_csv_colecao(c,"/tmp/restaurantes.csv"); return c;}
Restaurante* buscar_por_id(ColecaoRestaurantes*c,int id){for(int i=0;i<c->tamanho;i++)if(c->restaurantes[i]->id==id)return c->restaurantes[i]; return NULL;}

/* ===== Fila encadeada ===== */
typedef struct No { Restaurante* restaurante; struct No* proximo; } No;
typedef struct { No* primeiro; No* ultimo; int tamanho; } Fila;

Fila* fila_nova() {
    Fila* f = calloc(1,sizeof(Fila));
    f->primeiro = calloc(1,sizeof(No));
    f->ultimo = f->primeiro;
    return f;
}
void enfileirar(Fila* f, Restaurante* r) {
    No* n = calloc(1,sizeof(No));
    n->restaurante = r;
    f->ultimo->proximo = n;
    f->ultimo = n;
    f->tamanho++;
}
Restaurante* desenfileirar(Fila* f) {
    if (f->tamanho == 0) return NULL;
    No* alvo = f->primeiro->proximo;
    Restaurante* r = alvo->restaurante;
    f->primeiro->proximo = alvo->proximo;
    if (f->ultimo == alvo) f->ultimo = f->primeiro;
    free(alvo); f->tamanho--;
    return r;
}
void mostrar(Fila* f) {
    char b[1024];
    for (No* n = f->primeiro->proximo; n; n = n->proximo) {
        formatar_restaurante(n->restaurante, b);
        printf("%s\n", b);
    }
}

int main() {
    ColecaoRestaurantes* col = ler_csv();
    Fila* fila = fila_nova();
    char linha[64];
    while (fgets(linha,sizeof(linha),stdin)) {
        linha[strcspn(linha,"\r\n")]='\0';
        if (!strcmp(linha,"-1")) break;
        if (linha[0]=='\0') continue;
        Restaurante* r = buscar_por_id(col, atoi(linha));
        if (r) enfileirar(fila, r);
    }
    int n; if (fscanf(stdin,"%d ",&n)!=1) n=0;
    char cmd[64];
    for (int i = 0; i < n; i++) {
        if (!fgets(cmd,sizeof(cmd),stdin)) break;
        cmd[strcspn(cmd,"\r\n")]='\0';
        if (strncmp(cmd,"I ",2)==0) {
            int id = atoi(cmd+2);
            enfileirar(fila, buscar_por_id(col, id));
        } else if (!strcmp(cmd,"R")) {
            Restaurante* r = desenfileirar(fila);
            if (r) printf("(R)%s\n", r->nome);
        }
    }
    mostrar(fila);
    return 0;
}

