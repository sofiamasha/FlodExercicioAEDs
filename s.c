#include <stdio.h>
#include <string.h>

#define MAX 1000

// pilha simples
typedef struct {
    char v[MAX];
    int topo;
} Pilha;

// inicializa pilha
void iniciar(Pilha* p) {
    p->topo = -1;
}

// empilha
void push(Pilha* p, char c) {
    p->topo++;
    p->v[p->topo] = c;
}

// desempilha
char pop(Pilha* p) {
    char c = p->v[p->topo];
    p->topo--;
    return c;
}

// verifica se está vazia
int vazia(Pilha* p) {
    if (p->topo == -1) {
        return 1;
    }
    return 0;
}

// verifica se combina
int combina(char abre, char fecha) {
    if (abre == '(' && fecha == ')') {
        return 1;
    }
    if (abre == '[' && fecha == ']') {
        return 1;
    }
    if (abre == '{' && fecha == '}') {
        return 1;
    }
    return 0;
}

int main() {

    int N;
    scanf("%d", &N);

    char linha[MAX];

    // limpa enter do scanf
    getchar();

    for (int i = 0; i < N; i++) {

        fgets(linha, MAX, stdin);

        Pilha p;
        iniciar(&p);

        int erro = 0;

        for (int j = 0; j < strlen(linha); j++) {

            char c = linha[j];

            // se for abertura
            if (c == '(' || c == '[' || c == '{') {
                push(&p, c);
            }

            // se for fechamento
            if (c == ')' || c == ']' || c == '}') {

                // se não tem nada pra fechar → erro direto
                if (vazia(&p)) {
                    erro = 1;
                } else {
                    char topo = pop(&p);

                    // se não combina → erro
                    if (combina(topo, c) == 0) {
                        erro = 1;
                    }
                }
            }
        }

        // se sobrou coisa na pilha → inválido
        if (erro == 1 || vazia(&p) == 0) {
            printf("Expressao invalida\n");
        } else {
            printf("Expressao valida\n");
        }
    }

    return 0;
}