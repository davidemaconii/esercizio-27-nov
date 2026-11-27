package esercizio27nov;

public class ClienteTest {

	public static void main(String[] args) {
		Cliente mioCliente = new Cliente();
		// inizializzazione campi dell'istanza
		 

		mioCliente.clienteID = 20167;
		mioCliente.clienteNuovo = true;
		mioCliente.totaleAcquisti = 39.50;
		
		mioCliente.displayInfoCliente();
	}

}
