package authorizations.intrastructure;

import affiliates.application.AffiliateOutputPort;
import affiliates.domain.Affiliate;
import authorizations.application.VerifyCoverage;
import authorizations.domain.Benefits;
import authorizations.domain.Coverage;
import authorizations.domain.Document;

public class AffiliatesVerifyCoverageAntiCorruption implements VerifyCoverage {

	private final AffiliateOutputPort affiliateOutputPort;
	
	public AffiliatesVerifyCoverageAntiCorruption(
			final AffiliateOutputPort affiliateOutputPort) {
		this.affiliateOutputPort = affiliateOutputPort;
	}
	
	@Override
	public Coverage verify(
			final Document document, 
			final Benefits benefits) {
		String documentCode = document.getValue();
		Affiliate affiliate = affiliateOutputPort.findByDocument(documentCode);	
		if(affiliate == null) 
			return new Coverage(false, "affiliate not found!");
		if(!affiliate.isActive()) 
			return new Coverage(false, "affiliate inactive");
		boolean include = affiliate.hasBenefits(BenefitsTranslator.toBenefits(benefits));
		if(!include) 
			return new Coverage(false, "No includes plan");
		return new Coverage(true, "Valid Coverage");
	}

}
