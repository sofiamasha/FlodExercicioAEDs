#include <stdio.h>
#include <stdlib.h>
/**
 * Is Recursivo
 * @author Lanna Santos da Silva
 */

// tira o \n que o fgets sempre coloca no final
void removerQuebraLinha(char* str) {
    for (int i = 0; str[i] != '\0'; i++) {
        if (str[i] == '\n') {
            str[i] = '\0';
            break;
        }
    }
}

// compara manualmente com "FIM" 
int eIgualAFim(char* str) {
    return (str[0] == 'F' && str[1] == 'I' && str[2] == 'M' && str[3] == '\0');
}

int X1(char* string) {
    // verifica se é só vogal
    if (*string == '\0') return 1;
    if (*string == 'a' || *string == 'e' || *string == 'i' || *string == 'o' || *string == 'u' ||
        *string == 'A' || *string == 'E' || *string == 'I' || *string == 'O' || *string == 'U') {
        return X1(string + 1);
    }
    return 0;
}

int X2(char* string) {
    // verifica se é só consoante
    if (*string == '\0') return 1;
    
    // se não for letra, já falha
    if (!((*string >= 'a' && *string <= 'z') || (*string >= 'A' && *string <= 'Z'))) return 0;
    
    // se for vogal, não pode
    if (*string == 'a' || *string == 'e' || *string == 'i' || *string == 'o' || *string == 'u' ||
        *string == 'A' || *string == 'E' || *string == 'I' || *string == 'O' || *string == 'U') return 0;
    
    return X2(string + 1);
}

int X3(char* string) {
    // verifica se é inteiro 
    if (*string == '\0') return 1;
    if (*string >= '0' && *string <= '9') return X3(string + 1);
    return 0;
}

int X4(char* string, int ponto) {
    // verifica se é número real (com . ou ,)
    if (*string == '\0') return 1;
    
    // controla quantos pontos/virgulas tem
    if (*string == '.' || *string == ',') {
        ponto++;
        if (ponto > 1) return 0;
        return X4(string + 1, ponto);
    }
    
    if (*string >= '0' && *string <= '9') return X4(string + 1, ponto);
    return 0;
}

int main() {
    char string[1000]; // tamanho maior pra evitar problema

    while (fgets(string, 1000, stdin) != NULL) {
        removerQuebraLinha(string);

        if (eIgualAFim(string)) break;

        // X1 - vogais
        if (X1(string)) printf("SIM "); else printf("NAO ");
        
        // X2 - consoantes
        if (X2(string)) printf("SIM "); else printf("NAO ");
        
        // X3 - inteiro
        if (X3(string)) printf("SIM "); else printf("NAO ");
        
        // X4 - real
        if (X4(string, 0)) printf("SIM\n"); else printf("NAO\n");
    }

    return 0;
}