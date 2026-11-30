package enumerations;

/** Huit orientations du drone, diagonales comprises. Le Nord diminue Y, l'Est augmente X. */
public enum EDirectionAerien {

	NORTH("N", 0, -1), NORTHEAST("NE", 1, -1), NORTHWEST("NW", -1, -1), EAST("E", 1, 0),
	WEST("W", -1, 0), SOUTHEAST("SE", 1, 1), SOUTHWEST("SW", -1, 1), SOUTH("S", 0, 1);

	private final String code;
	private final int dx;
	private final int dy;

	EDirectionAerien(String code, int dx, int dy) {
		this.code = code;
		this.dx = dx;
		this.dy = dy;
	}

	protected String getCode() {
		return code;
	}

	public int getDx() {
		return dx;
	}

	public int getDy() {
		return dy;
	}

	/** @return l'orientation correspondant à un code (N, NE, E, SE, S, SW, W, NW). */
	public static EDirectionAerien fromCode(String code) {
		for (EDirectionAerien direction : values()) {
			if (direction.code.equals(code)) {
				return direction;
			}
		}
		throw new IllegalArgumentException("Orientation inconnue : " + code);
	}

	/** @return l'orientation correspondant à un pas (dx, dy), chaque composante valant -1, 0 ou 1. */
	public static EDirectionAerien depuis(int dx, int dy) {
		for (EDirectionAerien direction : values()) {
			if (direction.dx == dx && direction.dy == dy) {
				return direction;
			}
		}
		throw new IllegalArgumentException("Aucune orientation pour (" + dx + ", " + dy + ")");
	}
}
