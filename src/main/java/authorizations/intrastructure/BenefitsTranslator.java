package authorizations.intrastructure;

import authorizations.domain.Benefits;

public class BenefitsTranslator {

	public static String toBenefits(
			final Benefits benefits) {
		return "BEN-" + benefits.getCode();
	}
	
}
