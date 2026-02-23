package affiliates.application;

import affiliates.domain.Affiliate;

public interface AffiliateOutputPort {

	Affiliate findByDocument(String document);
	
}
