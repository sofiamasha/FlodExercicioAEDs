#include <stdio.h>

int Soma(int n){
    if(n == 0){
        return 0;
    }
    // Exemplo: 154 % 10 = 4
    // Soma(154) = 4 + Soma(15)
    // Soma(15) = 5 + Soma(1)
    // Soma(1) = 1 + Soma(0)
    return (n % 10) + Soma(n / 10);
}

int ehFim(char s[]){
    return (s[0]=='F' && s[1]=='I' && s[2]=='M' && s[3]=='\0');
}

int strParaInt(char s[]){
    int num = 0;

    for(int i = 0; s[i] != '\0'; i++){
        num = num * 10 + (s[i] - '0');
    }

    return num;
}

int main(){
    char entrada[100];

    while(1){
        scanf("%s", entrada);

        if(ehFim(entrada)){
            break;
        }

        int num = strParaInt(entrada);

        printf("%d\n", Soma(num));
    }

    return 0;
}