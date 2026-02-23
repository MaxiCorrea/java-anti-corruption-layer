package authorizations.domain;

public class Coverage {

	private final boolean isCovered;
	private final String reason;
	
	public Coverage(
			final boolean isCovered,
			final String reason) {
		this.isCovered = isCovered;
		this.reason = reason;
	}
	
	public boolean isCovered() {
		return isCovered;
	}
	
	public String getReason() {
		return reason;
	}
	
}
