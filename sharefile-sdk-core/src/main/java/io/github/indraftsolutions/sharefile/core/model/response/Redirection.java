package io.github.indraftsolutions.sharefile.core.model.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.Instant;
import lombok.Getter;
import lombok.Setter;

/**
 * Response payload describing a redirect target for an item resource.
 *
 * <p>See {@code docs/API_REFERENCE.md}, sections 13.13.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@Getter
@Setter
public class Redirection {

  /** Creates an empty Redirection instance. */
  public Redirection() {}

  /** Redirect target URI. */
  @JsonProperty("Uri")
  private String uri;

  /** Whether the redirect target is available. */
  @JsonProperty("Available")
  private Boolean available;

  /** Expiration timestamp of the redirect target. */
  @JsonProperty("Expiration")
  private Instant expiration;
}
