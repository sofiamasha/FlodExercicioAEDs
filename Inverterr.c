#include <stdio.h>
#include <string.h>

void inverter(char s[]){
    int tam = strlen(s);
    for(int i = tam - 1; i >= 0; i--){
        printf("%c", s[i]);
    }
    printf("\n");
}

int main(){
    char entrada[100];

    while(fgets(entrada, 100, stdin) != NULL){
        entrada[strcspn(entrada, "\n")] = '\0';

        if(strcmp(entrada, "FIM") == 0){
            break;
        }

        inverter(entrada);
    }

    return 0;
}