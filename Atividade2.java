package atividades;
import java.util.Scanner;
public class Atividade2 {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	double salario=0,filhos=0,mediaS,mediaF,contador=0,totalS=0,totalF=0;
	System.out.println("Digite o valor do salario ou um número negativo para sair");
	salario=sc.nextDouble();
	while(salario>=0) {
	System.out.println("Digite a quantidade de filhos que você possui");
	filhos=sc.nextDouble();
	contador++;
	totalS+=salario;
	totalF+=filhos;
	System.out.println("Digite o valor do salario ou um número negativo para sair");
	salario=sc.nextDouble();
	}
	mediaS=totalS/contador;
	mediaF=totalF/contador;
	System.out.println("A media salarial é: "+mediaS);
	System.out.println("A media de filhos é: "+mediaF);
	sc.close();}}