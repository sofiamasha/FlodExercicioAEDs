#include <string.h>
#include <stdio.h>
int main(){
char s[100];
int i=0, j=0;
int palindromo=1;

while(fgets(s,100,stdin)!=NULL){
	if(s[0]=='F' && s[1]=='I' && s[2]=='M' && s[3]=='\n'){
		break;}
	i=0;
	j=0;
	palindromo=1;
while(s[j]!='\0' && s[j]!='\n'){
j++;}

j--;
while(i<j){
if(s[i]!=s[j]){
palindromo=0;
break;}
i++;
j--;}
if(palindromo==1){
printf("SIM\n");
}else{
printf("NAO\n");
}
}
return 0;
}




