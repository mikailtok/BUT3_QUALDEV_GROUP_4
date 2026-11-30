package enumerations;

/** A avancer, G/D pivoter de 45°, H monter, B descendre, S vol stationnaire. */
public enum EDeplacementAerien {

	A(1), G(0), D(0), H(1), B(-1), S(0);

	private int nombreCases;

	public int getNombreCases() {
		return nombreCases;
	}

	EDeplacementAerien(int nombreCases) {
		this.nombreCases = nombreCases;
	}
}
