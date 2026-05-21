#include <stdio.h>
#include <string.h>

// transforma em minusculo (pra nao diferenciar A de a)
char minusculo(char c){
    if(c >= 'A' && c <= 'Z'){
        c = c + 32;
    }
    return c;
}

int Anagrama(char s1[], char s2[]){

    int tam1 = strlen(s1);
    int tam2 = strlen(s2);

    // se tamanhos são diferentes, ja nao é
    if(tam1 != tam2)
        return 0;

    // percorre a primeira palavra
    for(int i = 0; i < tam1; i++){

        char c1 = minusculo(s1[i]);
        int achou = 0; // controla se encontrou a letra

        // procura na segunda palavra
        for(int j = 0; j < tam2; j++){

            char c2 = minusculo(s2[j]);

            if(c1 == c2){
                s2[j] = '*'; // marca como usado
                achou = 1;
                break;
            }
        }

        // se nao achou alguma letra, nao eh anagrama
        if(achou == 0)
            return 0;
    }

    return 1; // se passou por tudo, é anagrama
}

int main(){

    char p1[100];
    char p2[100];

    scanf("%s", p1);

    // le ate FIM
    while(strcmp(p1, "FIM") != 0){

        scanf("%s", p2); // le a segunda palavra

        if(Anagrama(p1, p2))
            printf("SIM\n");
        else
            printf("NAO\n");

        scanf("%s", p1); // proxima entrada
    }

    return 0;
}