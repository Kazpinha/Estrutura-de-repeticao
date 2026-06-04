	package atividades;
	import java.util.Scanner;
	public class Atividade7 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		double notas,maior=0,menor=0;
		
		for(int i=0;i<5;i++) {
			System.out.println("Digite a nota de um aluno");
			notas=sc.nextDouble();
			if (i == 0) {
			    maior = notas;
			    menor = notas;}else {
			if(notas>maior) {
				maior=notas;
			}
			if(notas<menor) {
				menor=notas;
			}}
		}
		System.out.println("a maior nota é: "+maior);
		System.out.println("a menor nota é: "+menor);
		sc.close();}}