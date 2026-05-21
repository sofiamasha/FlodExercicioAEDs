
/**
 * Verificação de Anagrama
 * @author Lanna Santos da Silva
 */

#include <stdio.h>
#include <string.h>

int minusculo(char c){
    if(c >= 'A' && c <= 'Z'){
        c = c + 32;
    }
    return c;
}

int anagrama(char *p1, char *p2){

    int tam1 = strlen(p1);
    int tam2 = strlen(p2);

    if(tam1 != tam2) return 0;

    int usado[50] = {0};

    for(int i = 0; i < tam1; i++){

        char c1 = minusculo(p1[i]);
        int achou = 0;

        for(int j = 0; j < tam2; j++){

            char c2 = minusculo(p2[j]);

            if(c1 == c2 && usado[j] == 0){
                usado[j] = 1;
                achou = 1;
                break;
            }
        }

        if(!achou) return 0;
    }

    return 1;
}

int main(){

    char palavra1[50];
    char palavra2[50];

    scanf("%s", palavra1);

    while(strcmp(palavra1, "FIM") != 0){

        scanf("%s", palavra2);

        if(anagrama(palavra1, palavra2))
            printf("SIM\n");
        else
            printf("NAO\n");

        scanf("%s", palavra1);
    }

    return 0;
}