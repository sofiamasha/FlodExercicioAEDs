#include <stdio.h>
int sub(char s[]){
    int maior = 0;
    int tam = 0;

    // pega tamanho da string
    while(s[tam] != '\0' && s[tam] != '\n'){
        tam++;
    }

    // percorre cada inicio
    for(int i = 0; i < tam; i++){

        int atual = 0;

        // vai andando a partir do i
        for(int j = i; j < tam; j++){

            int repetiu = 0;

            //verifica se repetiu
            for(int k = i; k < j; k++){
                if(s[k] == s[j]){
                    repetiu = 1;
                    break;
                }
            }

            if(repetiu == 1){
                break;
            }

            atual++;

            if(atual > maior){
                maior = atual;
            }
        }
    }

    return maior;
}

int main(){
    char linha[100];

    while(fgets(linha, 100, stdin) != NULL){

        // para no FIM
        if(linha[0]=='F' && linha[1]=='I' && linha[2]=='M'){
            break;
        }

        int resp = sub(linha);

        printf("%d\n", resp);
    }

    return 0;
}