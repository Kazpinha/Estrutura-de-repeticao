package atividades;
import java.util.Scanner;
public class Atividade1 {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	double matricula,nota1,nota2,nota3,media;
	System.out.println("informe uma matricla valida");
	matricula = sc.nextDouble();
	while (matricula<=0) {
	System.out.println("matricula invalida tente novamente");	
	System.out.println("informe uma matricla valida");
	matricula = sc.nextDouble();
	}	
	System.out.println("Digite a primeira nota");	
	nota1 =sc.nextDouble();
	System.out.println("digite a segunda nota");	
	nota2 =sc.nextDouble();
	System.out.println("digite a terceira nota");	
	nota3=sc.nextDouble();
	
	media= (nota1+nota2+nota3)/(3);
	System.out.println("sua media é "+media);
	if(media >=70) { System.out.println("Aprovado");}
	else if (media >= 60 && media <70) {System.out.println("Exame");}
	else if(media<60) {System.out.println("Reprovado");	}
	sc.close();}}