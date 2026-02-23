package authorizations.application;

import authorizations.domain.Benefits;
import authorizations.domain.Coverage;
import authorizations.domain.Document;

public interface VerifyCoverage {

	Coverage verify(Document document, Benefits benefits);
	
}
