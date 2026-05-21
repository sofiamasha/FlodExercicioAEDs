#include <stdio.h>
#include <string.h>

// metodo que imprime a string invertida
void inverter(char s[]){
    int tam = strlen(s); // pega o tamanho da string

    // percorre de tras pra frente
    for(int i = tam - 1; i >= 0; i--){
        printf("%c", s[i]); // imprime caractere por caractere
    }

    printf("\n"); // quebra linha no final
}

int main(){
    char entrada[100];

    // le as linhas ate encontrar FIM
    while(fgets(entrada, 100, stdin) != NULL){

        // tira o \n que o fgets coloca no final
        entrada[strcspn(entrada, "\n")] = '\0';

        // para quando for FIM
        if(strcmp(entrada, "FIM") == 0){
            break;
        }

        inverter(entrada); // chama o metodo
    }

    return 0;
}