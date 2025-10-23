package ModelPOO2;

import java.util.Random;

public class AnimalEstimacao implements InterfaceAve{
	//ATRIBUTOS
	private String nome;
	private int idade;
	private String especie;
	private String raca;
	private String porte;
	private String sexo;
	private int saciedade = 0;
	private int energia = 10;
	private int humor = 0;
	//MÉTODOS
	
	public void exibirDados() {
		System.out.println("Nome: " + nome);
		System.out.println("Idade: " + idade);
		System.out.println("Especie: " + especie);
		System.out.println("Raça; " + raca);
		System.out.println("Porte: " + porte);
		System.out.println("Sexo: " + sexo);
		System.out.println("Pontos de saciedade: " + saciedade);
		System.out.println("Pontos de humor: " + humor);
		System.out.println("Pontos de energia: " + energia);
		
	}
	
	public void alimentarAnimal () {
		int alimentar = saciedade + 10;
		saciedade = alimentar;
	}
	
	public void brincarAnimal() {
		int gastoEnergia = energia -= 1;
		int  ganhoHumor= humor += 1;
		int gastoSaciedade = saciedade -= 2;
		System.out.println(nome + " está se divertindo! ele está com: " + "\n" + gastoEnergia + " pontos de energia"
				+ "\n"
				+ "\n" + ganhoHumor + " pontos de humor");
		
	}
	
	public void levarAoVeterinario(int diaConsulta, String mesConsulta ) {
		int gastoHumor = humor -= 2;
		String consulta = "Parabéns, o dia que você marcou a consulta foi: " + diaConsulta + "/" + mesConsulta;
		System.out.println(consulta);
	}
			
	public void passearAnimal(String localPasseio) {
		int gastoEnergia = energia -= 3;
		int  ganhoHumor = humor += 4;
		int gastoSaciedade = saciedade -= 5;
		System.out.println(nome + " está muito feliz por passear em: " + localPasseio);
	}
	
	public void darBanho() {
		int ganhoEnergia = energia += 1;
		System.out.println(nome + " está bem limpinho!");
	}
	
	public void treinarAnimal() throws InterruptedException {
		for (int i = 1; i < 4; i++) {
			System.out.println(i);
			Thread.sleep(1000);
		}
		Random random = new Random();
		int i = 5;
		int u = random.nextInt(10);	
		boolean continuar = true;
		while (continuar) {
			if (i < u) {
				System.out.println("Que pena! Dessa vez " + nome + " não aprendeu o comando ");
				int gastoEnergia = energia -= 5;
				continuar = false;
			}else {
				System.out.println("Muito bem! " + nome + " se divertiu demais aprendendo o novo comando!");
				int ganhoEnergia = energia += 2;
				int ganhoHumor = humor += 5;
				continuar = false;
			}
	}
	}
	
	public void dormirAnimal() {
		int ganhoEnergia = energia += 10;
		System.out.println("Bons sonhos " + nome + "!");
	}
	
	@Override
	public void amarAnimal() {
		System.out.println(nome + " está se sentindo amado!");
	}
	
	@Override
	public void cuidarAnimal() {
		System.out.println(nome + " está se sentindo cuidado!");
	}

	

	
	
	
	//GETTERS AND SETTERS
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public int getIdade() {
		return idade;
	}
	public void setIdade(int idade) {
		this.idade = idade;
	}
	public String getEspecie() {
		return especie;
	}
	public void setEspecie(String especie) {
		this.especie = especie;
	}
	public String getRaca() {
		return raca;
	}
	public void setRaca(String raca) {
		this.raca = raca;
	}
	public String getPorte() {
		return porte;
	}
	public void setPorte(String porte) {
		this.porte = porte;
	}
	public String getSexo() {
		return sexo;
	}
	public void setSexo(String sexo) {
		this.sexo = sexo;
	}
	public int getSaciedade() {
		if (saciedade <= 5) {
			System.out.println(nome +" está faminto" + "\n" + "(Para deixá-lo saciado, sua saciedade tem que ser maior que 5)" + "\n" + "seu nível de saciedade é: ");
		}else if(saciedade >5){
			System.out.println(nome + " está alimentado, seu nível de saciedade é: ");
		}
		return saciedade;
	}
	public void setSaciedade(int saciedade) {
		this.saciedade = saciedade;
		}
	public int getEnergia() {
		return energia;
	}
	public void setEnergia(int energia) {
		this.energia = energia;
	}
	public int getHumor() {
		if (humor < 5) {
			System.out.println(nome + " está triste." + "\n" + "Seus pontos de humor são: " );
		}else {
			System.out.println(nome + " está feliz!" + "\n" + "Seus pontos de humor são: ");
		}
		return humor;
	}
	public void setHumor(int humor) {
		this.humor = humor;
	}
	}