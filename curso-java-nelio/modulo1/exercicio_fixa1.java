import java.util.Locale;
public class exercicio_fixa1 { 

public static void main(String[]args){

/* criar um código que exiba as informações pedidas no exercício
    seção 4- Estrutura sequencial 
    exercício 1
 */

String product1 = "Computer";
String product2 = "Office desk";
int age = 30;
int code = 5290;
char gender = 'F';
double price1 = 2100.0;
double price2 = 650.50;
double measure = 53.234567;

System.out.printf("Products: \n%s, which price is $%.2f \n",product1,price1);
System.out.printf("%s, which price is $%.2f \n",product2,price2);
System.out.printf("\nRecord: %d years old, code %d and gender: %c\n",age,code,gender);
System.out.printf("\nMeasue with eight decimal places: %.8f\n",measure);
System.out.printf("Rouded (three decimal places): %.3f\n", measure);
Locale.setDefault(Locale.US);
System.out.printf("US decimal point: %.3f\n",measure);

/*
    O comando printf é utilizado para formatar a saída de dados, onde:
    %s - para string   
    %d - para inteiro 
    %c - para caractere
    %f - para número de ponto flutuante (decimal)
    %.2f - para número de ponto flutuante com 2 casas decimais
    %.3f - para número de ponto flutuante com 3 casas decimais
    %.8f - para número de ponto flutuante com 8 casas decimais

    O comando Locale.setDefault(Locale.US) é utilizado para definir o formato de saída de números decimais, onde o ponto é utilizado como separador decimal, em vez da vírgula, que é comum em alguns países.
    como o locale é um acesso a um recurso da biblioteca nativa do java devemos importar a classe Locale do pacote java.util para utilizá-la no código.
 */

 }
}