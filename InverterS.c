#include <stdio.h>

// verifica se mandou FIM
int Fim(char s[]){
    return (s[0]=='F' && s[1]=='I' && s[2]=='M' && s[3]=='\0');
}


void inverter(char s[]){

    int tam = 0; //inicializa com 0 p n dar erro

    // cO /0 ve onde ela termina e descobre qual o tamanho dela pra eu inveter, ja q em c nao tem length
    while(s[tam] != '\0'){
        tam++;
    }

    //Inverte a string
    for(int i = tam - 1; i >= 0; i--){
        printf("%c", s[i]);
    }

    printf("\n");
}

int main(){

    char s[100];

    while(1){ // encquanto for verdade entra no loop se der fim acaba, se nao roda o progrtama

        scanf("%s", s);

        if(Fim(s)){
            break;
        }

        inverter(s);
    }

    return 0;
}