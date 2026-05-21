#include <stdio.h>
#include <stdlib.h>

// metodo recursivo pra somar os digitos
int SomaDigitos(int n){

    // se for um unico digito, retorna ele mesmo
    if(n <= 9){
        return n;
    }

    // separa ultimo digito e soma com o resto
    int ultimo = n % 10;      // pega o ultimo digito  ex: 123%10= 3
    int resto = n / 10;       // remove o ultimo digito  ex: 123/10= 12 pra ir andando com o numero

    return ultimo + SomaDigitos(resto); //na bendida prova esqueci desse parênteses q chama a variável q eu quero
}

int main(){
    char entrada[100];

    // le como string pra poder verificar FIM
    scanf("%s", entrada);

    // continua ate ser FIM
    while(!(entrada[0]=='F' && entrada[1]=='I' && entrada[2]=='M' && entrada[3]=='\0')){

        int num = atoi(entrada); // converte pra inteiro  ex: int x = atoi("123");

        int resp = SomaDigitos(num); // chama o metodo

        printf("%d\n", resp);

        // proxima entrada
        scanf("%s", entrada);
    }

    return 0;
}