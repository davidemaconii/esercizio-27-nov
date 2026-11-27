package esercizio27nov;

public class Cliente {
	public int clienteID;
	public boolean clienteNuovo;
	public double totaleAcquisti;
	
	public void displayInfoCliente() {
		System.out.println("ID del cliente " + clienteID);
		System.out.println("Cliente nuovo: " + clienteNuovo);
		System.out.println("Totale acquisti: " + totaleAcquisti + " euro");
	}
}
