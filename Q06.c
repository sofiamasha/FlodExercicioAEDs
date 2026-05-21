#include<stdio.h>
#include<stdlib.h>
void BarraN(char *str);
void Dividir(char *str,char *str1,char *str2,int tam);
int Tam(char str[1000]);
int Anagrama(char str[1000],char str2[1000]);
int Fim(char str[1000]);
int main(){
	char str[1000],str1[1000],str2[1000];
	fgets(str,1000,stdin);
	BarraN(str);
	for(int i=0;Fim(str)!=1;i++){	
		Dividir(str,str1,str2,Tam(str));
		if((Anagrama(str1,str2))==1)
			printf("SIM\n");
		else
			printf("NÃO\n");
		str[0]='\0';
		str1[0]='\0';
		str2[0]='\0';
		fgets(str,1000,stdin);
		BarraN(str);
	}
	
	
}
void BarraN(char *str){
	for(int i=0;str[i]!='\0';i++){ //tirar o \n
                if(str[i]=='\n'){
			  str[i]='\0';
			  break;
		}
	 }
}	
void Dividir(char *str,char *str1,char *str2,int tam){
	int pont=0;
	for(int i=0;i<tam;i++){
		if(str[i]=='-'){
			pont=i;
			break;
		}
	}
	int j=0;
	for(int i=0;i<pont;i++){//copia a primeira parte da string
		if(str[i]!=' '&& str[i] != '\n')
			str1[j++] = str[i];
	}
	str1[j]='\0';
	j=0;
	for(int i=pont+1;i<tam;i++){//copia a segunda string
		if(str[i] != ' ' && str[i] != '\n')
			str2[j++] = str[i];
	}
	str2[j]='\0';
}
int Tam(char str[1000]){
	int i=0;

	while(str[i]!='\0')
		i++;
	return i;
}
int Anagrama(char str[1000],char str2[1000]){
	if(Tam(str) != Tam(str2))
    	return 0;
		
	int count[256]={0};//array para comparar com os array, ele ta iniciado com todas as posicoes zeradas
	for(int i=0;str[i]!='\0';i++){
		char c = str[i];
		if(c >= 'A' && c <= 'Z')//n distinguir minuscula de maiuscula
			    c += 32;
		count[(int)c]++; //essa parte é dificil de entender, mas estou pegando o valor ascc do char na posicao i e colocando ele na posicao do vetor count e incrementando +1 dentro 
	}
	for(int i=0;str2[i]!='\0';i++){
		char c = str2[i];
		if(c >= 'A' && c <= 'Z')
			    c += 32;

		count[(int)c]--;//subtraindo com a str2 e vou comparar se zerou ou n
	}
	for(int i=0;i<256;i++){
		if(count[i]!=0)
			return 0;
	}
	return 1;	
}	
int Fim(char str[1000]){
	if(str[0]=='F' && str[1]=='I' && str[2]=='M' && str[3]=='\0')
		return 1;
	else
		return 0;
}