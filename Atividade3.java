package atividades;
import java.util.Scanner;
public class Atividade3 {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	int valor,dobro;
	for(int i=0;i<5;i++) {
		System.out.println("Digite um valor");
		valor=sc.nextInt();
		dobro= valor*2;
		System.out.println("O valor dobrado é: "+dobro);	
	}
	sc.close();}}