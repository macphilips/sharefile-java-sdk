package io.github.indraftsolutions.sharefile.core.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.indraftsolutions.sharefile.core.model.response.AccountPreferences;
import io.github.indraftsolutions.sharefile.core.model.response.Branding;
import io.github.indraftsolutions.sharefile.core.model.response.SSOAccountProvider;
import lombok.Getter;
import lombok.Setter;

/** Represents a ShareFile account and its account-level settings. */
@Getter
@Setter
public class Account extends ODataEntity {

  /** Creates an empty Account instance. */
  public Account() {}

  @JsonProperty("Subdomain")
  private String subdomain;

  @JsonProperty("Preferences")
  private AccountPreferences preferences;

  @JsonProperty("Branding")
  private Branding branding;

  @JsonProperty("SSO")
  private SSOAccountProvider sso;
}
