package enums;

public enum TaxiStatus {
	FREE("free"),
	ON_TRIP("on-trip");
	
	protected final String message;
	private TaxiStatus(String string) {
		this.message = string;
	}
	
	public String getStatus() {
		return this.message;
	}
}
