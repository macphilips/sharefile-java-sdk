package io.github.indraftsolutions.sharefile.core.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.indraftsolutions.sharefile.core.model.response.AccountPreferences;
import io.github.indraftsolutions.sharefile.core.model.response.Branding;
import io.github.indraftsolutions.sharefile.core.model.response.SSOAccountProvider;
import lombok.Getter;
import lombok.Setter;

/**
 * Represents a ShareFile account and its account-level settings.
 *
 * <p>Property definitions: {@code docs/API_REFERENCE.md}, section 13.7.
 */
@Getter
@Setter
public class Account extends ODataEntity {

  /** Creates an empty Account instance. */
  public Account() {}

  /** Account subdomain. */
  @JsonProperty("Subdomain")
  private String subdomain;

  /** Account preferences. */
  @JsonProperty("Preferences")
  private AccountPreferences preferences;

  /** Branding settings. */
  @JsonProperty("Branding")
  private Branding branding;

  /** SSO configuration. */
  @JsonProperty("SSO")
  private SSOAccountProvider sso;
}
