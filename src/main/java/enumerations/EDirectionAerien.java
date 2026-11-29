package enumerations;

public enum EDirectionAerien {

	NORTH("N"), NORTHEAST("NE"), NORTHWEST("NW"), EAST("E"), WEST("W"), SOUTHEAST("SE"), SOUTHWEST("SW"), SOUTH("S");

	private String code;

	protected String getCode() {
		return code;
	}

	EDirectionAerien(String code) {
		this.code = code;
	}

}
