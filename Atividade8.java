	package atividades;
	import java.util.Scanner;
	public class Atividade8 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		double peso,media=0,somador=0;
		int idade,contadorP=0;
		for(int i=0;i<7;i++) {
			System.out.println("Digite seu peso");
			peso=sc.nextDouble();
			if(peso >90) {
				contadorP++;
				}
			System.out.println("digite sua idade");
			idade=sc.nextInt();
		somador+=idade;

		}
		media=somador/7;
		System.out.println("existem "+contadorP+" pessoas com mais de 90 quilos");
		System.out.println("a media da idade das pessoas é "+media);
		
		
		sc.close();}}