package enumerations;

public enum EDeplacementAerien {

	A(1), G(0), D(0);

	private int nombreCases;

	public int getNombreCases() {
		return nombreCases;
	}

	EDeplacementAerien(int nombreCases) {
		this.nombreCases = nombreCases;
	}
}
