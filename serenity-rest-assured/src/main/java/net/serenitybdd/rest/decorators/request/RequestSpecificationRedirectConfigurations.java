package net.serenitybdd.rest.decorators.request;

import io.restassured.internal.RedirectSpecificationImpl;
import io.restassured.internal.http.exchange.RedirectSettings;
import io.restassured.internal.RequestSpecificationImpl;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.RedirectSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;

/**
 * User: YamStranger
 * Date: 3/16/16
 * Time: 2:08 PM
 */
abstract class RequestSpecificationRedirectConfigurations extends RequestSpecificationBodyConfigurations
        implements FilterableRequestSpecification {
    private static final Logger log = LoggerFactory.getLogger(RequestSpecificationRedirectConfigurations.class);

    public RequestSpecificationRedirectConfigurations(RequestSpecificationImpl core) {
        super(core);
    }

    @Override
    public RedirectSpecification redirects() {
        return new RedirectSpecificationImpl(this, redirectOverrides());
    }

    protected RedirectSettings.Overrides redirectOverrides() {
        try {
            return (RedirectSettings.Overrides) this.helper.getValueFrom("redirects");
        } catch (Exception e) {
            throw new IllegalStateException
                    ("Can not get redirects from request, SerenityRest can work incorrectly");
        }
    }
}
