package io.github.indraftsolutions.sharefile.core.model.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.Instant;
import lombok.Getter;
import lombok.Setter;

/** Response payload describing a redirect target for an item resource. */
@JsonIgnoreProperties(ignoreUnknown = true)
@Getter
@Setter
public class Redirection {

  /** Creates an empty Redirection instance. */
  public Redirection() {}

  @JsonProperty("Uri")
  private String uri;

  @JsonProperty("Available")
  private Boolean available;

  @JsonProperty("Expiration")
  private Instant expiration;
}
