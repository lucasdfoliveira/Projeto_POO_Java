package POO2;

import ModelPOO2.AnimalEstimacao;
import java.util.Scanner;


public class Principal04 {

	public static void main(String[] args) throws InterruptedException {
		Scanner scan = new Scanner(System.in);
		AnimalEstimacao ae1 = new AnimalEstimacao();
		
		ae1.setNome("Roberto Carlos");
		ae1.setEspecie("Ave");
		ae1.setIdade(20);
		ae1.setPorte("Grande");
		ae1.setRaca("Sanhaçu");
		ae1.setSexo("Masculino");
		System.out.println("------------===Bem-Vindo===------------");
		boolean perguntaInicial = true;
		while (perguntaInicial) {
			System.out.println("Deseja inciar o seu animal? S/N");
			String carregar = scan.next();
			
		
		
			if (carregar.equalsIgnoreCase("s")){
			ae1.exibirDados();
			perguntaInicial = false;
			}else if (carregar.equalsIgnoreCase("n")){
				System.out.println("-------------=== Saída ===--------------" + "\n" + ""+ "\n" + "Bom descanso." + "\n" + "Jogo encerrado.");	
				System.exit(0);
			}else{
				System.out.println("Defina corretamente sua escolha!");
			}
		}
		scan.nextLine();
		boolean continuar = true;
		while(continuar) {
			Thread.sleep(3500);
			System.out.println(" ");
			System.out.println("------------=== Menu de atividades ===------------");
			System.out.println(" ");
			System.out.println("1 - Exibir meus dados." + "\n" + "\n" +
			"2 - Alimentar. (+10pts Saciedade)" + "\n" + "\n" +
			"3 - Brincar. (-1pts Energia / +1pts Humor)" + "\n" + "\n" +
			"4 - Levar ao veterinário. (-2pts Humor)" + "\n" + "\n" +
			"5 - Passear. (+2pts Humor / -3pts Energia)" + "\n" + "\n" +
			"6 - Dar banho. (+1pts Energia)" + "\n" + "\n" +
			"7 - Treinar. (Sucesso: +2pts Energia / +5pts Humor | Falha: -5pts Energia)" + "\n" + "\n" +
			"8 - Verificar felicidade." + "\n" + "\n" +
			"9 - Dormir. (+10pts Energia)" +  "\n" + "\n" +
			"10 - Encerrar.");
			int respostaAtividade = scan.nextInt();
			
			switch (respostaAtividade){
				case 1 -> {
					ae1.exibirDados();
					Thread.sleep(3000);
				}
				case 2 -> { System.out.println(ae1.getSaciedade());
							System.out.println("Deseja alimentá-lo? S/N ");
							String alimentar = scan.next();
							if (alimentar.equalsIgnoreCase("s")) {
									ae1.alimentarAnimal();
									System.out.println(ae1.getSaciedade());
							}else {
								System.out.println("Não deixe ele com fome, devemos cuidar dos animais.");
								}
								scan.nextLine();
					}
				case 3 -> ae1.brincarAnimal();
					
				case 4 -> {System.out.println("Deseja levar " + "nome" + " ao veterinário? S/N ");
							String respostaVeterinario = scan.next();
							
							
							if (respostaVeterinario.equalsIgnoreCase("s")) {
								System.out.println("Digite apenas a data do dia da consulta: ");
								int diaConsulta = scan.nextInt();
								
								System.out.println("Digite o mês da consulta: ");
								String mesConsulta = scan.next();
								ae1.levarAoVeterinario(diaConsulta, mesConsulta);
							}else {
								System.out.println("Tudo bem... sem veterinário!");
							}
							scan.nextLine();	
				}
				
				case 5 -> {System.out.println("Que legal! Para onde você deseja levar: "+ ae1.getNome() + "?");
				scan.nextLine();
							String localPasseio = scan.nextLine();
							
							ae1.passearAnimal(localPasseio);
				}
				
				case 6 -> ae1.darBanho();
				
				case 7 -> {System.out.println("Ótimo! Qual comando você deseja ensinar a " + ae1.getNome() + "?");
							scan.nextLine();
							String comandos = scan.nextLine();
							ae1.treinarAnimal();
					
				}
				
				case 8 -> System.out.println(ae1.getHumor());
				
				case 9 -> ae1.dormirAnimal();
				
				case 10 -> continuar = false;
				default -> System.out.println("Opção inválida!");
			}
			ae1.amarAnimal();
			ae1.cuidarAnimal();
		} 
		System.out.println("\n" +"------------" + "\n" + "" + "\n" +"Bom descanso." + "\n" + "Jogo encerrado.");
	}
}
	

