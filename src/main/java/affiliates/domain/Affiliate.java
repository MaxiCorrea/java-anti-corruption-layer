package affiliates.domain;

public class Affiliate {

	private final String document;
	private final Plan plan;
	private final AffiliateStatus status;
	
	public Affiliate(
			final String document,
			final Plan plan) {
		this.document = document;
		this.plan = plan;
		this.status = AffiliateStatus.ACTIVE;
	}
	
	public String getDocument() {
		return document;
	}
	
	public AffiliateStatus getStatus() {
		return status;
	}
	
	public boolean hasBenefits(
			final String codeBenefits) {
		return plan.includes(codeBenefits);
	}

	public boolean isActive() {
		return status == AffiliateStatus.ACTIVE;
	}
	
}
