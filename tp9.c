 #include <stdio.h>
/*A ideia b´asica ´e um simples deslocamento
de caracteres. Assim, por exemplo, se a chave utilizada para criptografar as
mensagens for 3,todas as ocorrˆencias do caractere ’a’ s˜ao substitu´ıdas pelo
caractere ’d’, as do ’b’ por ’e’, e assim sucessivamente. Crie um m´etodo iterativo
que recebe uma string como parˆametro e retorna outra contendo a entrada de forma 
cifrada. Neste exerc´ıcio, suponha a chave de ciframento trˆes.Na sa´ıda padr˜ao, 
para cada linha de entrada, escreva uma linha com a mensagem criptografada.*/

int Fim(char s[1000]){
    if(s[0]=='F' && s [1]=='I' && s[2]=='M' ){
        return 0; // se digitar FIM para o programa, retorno 0 pra parar o while
    }
    return 1; // se nao for FIM continua rodando
}            

void cifra(char s[], int i){
    if(s[i]=='\0' || s[i]=='\n'){
        return ; // caso base: chegou no fim da palavra, entao para a recursao
        
    }
    int soma= s[i]+3;
    printf("%c", soma); // imprime ja a letra cifrada (andando 3 casas)
    
   cifra(s, i+1); // chamada recursiva: vai pra proxima letra e repete tudo dnv tipo um "loop"
}

int main(){
    
    char p[1000];
    fgets(p, 1000, stdin); //recebo a palavra escrita
    
    while(Fim(p)){ //enquanto nao digitar fim
        cifra(p, 0); //chamo a funcao com a palavra digitada aqui pelo usuario
        printf("\n");
        fgets(p, 1000, stdin); //dentro do while recebo mais palavras
    }
    return 0;
} 