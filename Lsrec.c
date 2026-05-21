#include <stdio.h>
// tira o \n do final
void tiraEnter(char s[]){
    for(int i = 0; s[i] != '\0'; i++){
        if(s[i] == '\n'){
            s[i] = '\0';
            break;
        }
    }
}

// verifica se é FIM
int Fim(char s[]){
    return (s[0]=='F' && s[1]=='I' && s[2]=='M' && s[3]=='\0');
}

// verifica se é so vogal
int soVogal(char s[], int i){

    if(s[i] == '\0') return 1;

    if(!(s[i]=='a'||s[i]=='e'||s[i]=='i'||s[i]=='o'||s[i]=='u'||
         s[i]=='A'||s[i]=='E'||s[i]=='I'||s[i]=='O'||s[i]=='U'))
        return 0;

    return soVogal(s, i+1);
}

// verifica se é so consoante
int soConsoante(char s[], int i){

    if(s[i] == '\0') return 1;

    if(!((s[i]>='a'&&s[i]<='z')||(s[i]>='A'&&s[i]<='Z')))
        return 0;

    if(s[i]=='a'||s[i]=='e'||s[i]=='i'||s[i]=='o'||s[i]=='u'||
       s[i]=='A'||s[i]=='E'||s[i]=='I'||s[i]=='O'||s[i]=='U')
        return 0;

    return soConsoante(s, i+1);
}

// verifica se éinteiro
int inteiro(char s[], int i){

    if(s[i] == '\0') return 1;

    if(s[i]>='0' && s[i]<='9')
        return inteiro(s, i+1); //para ir andando

    return 0;
}

// verifica se é real
int real(char s[], int i, int ponto){

    if(s[i] == '\0') return 1;

    if(s[i]=='.' || s[i]==','){
        ponto++;

        if(ponto > 1) return 0;

        return real(s, i+1, ponto);
    }

    if(s[i]>='0' && s[i]<='9')
        return real(s, i+1, ponto);

    return 0;
}

int main(){
    char entrada[1000];

    while(fgets(entrada, 1000, stdin) != NULL){

        tiraEnter(entrada);

        if(Fim(entrada)) break;

        if(soVogal(entrada, 0)) printf("SIM "); else printf("NAO ");
        if(soConsoante(entrada, 0)) printf("SIM "); else printf("NAO ");
        if(inteiro(entrada, 0)) printf("SIM "); else printf("NAO ");
        if(real(entrada, 0, 0)) printf("SIM\n"); else printf("NAO\n");
    }

    return 0;
}