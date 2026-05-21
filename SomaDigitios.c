#include <stdio.h>

// soma os digitos recursivamente
int soma(int n){

    // se for um numero pequeno tipo 1 digito, retorna ele
    if(n < 10)
        return n;

    // pega ultimo digito e soma com o resto
    return (n % 10) + soma(n / 10); //aq vc chama a funcao recursiva(sei q esqueci disso na prova ok
}

// transforma string em numero
int Int(char s[]){
    int num = 0;

    for(int i = 0; s[i] != '\0'; i++){

        // ignora o enter
        if(s[i] == '\n')
            break;

        // se for numero, converte
        if(s[i] >= '0' && s[i] <= '9'){
            num = num * 10 + (s[i] - '0'); // vai montando o numero
        }
    }

    return num;
}

int main(){
    char linha[100];

    // le ate acabar entrada (EOF)
    while(fgets(linha, 100, stdin) != NULL){

        int n = Int(linha); // transforma p inteiro

        int resp = soma(n); // soma os digitos, a variavel resp armazena a soma

        printf("%d\n", resp);
    }

    return 0;
}