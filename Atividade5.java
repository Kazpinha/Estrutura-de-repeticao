package atividades;
import java.util.Scanner;
public class Atividade5 {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	double temperatura,totalT=0,media;
	for(int i=1;i<=10;i++) {
	System.out.println("digite a temperatura do "+ (i)+ " dia de janeiro");
	temperatura=sc.nextDouble();
	totalT+=temperatura;
	}
	media=totalT/10;
	System.out.println("A media da temperatura nos primeiros 10 dias de janeiro 2021 é : "+media);
	sc.close();}}