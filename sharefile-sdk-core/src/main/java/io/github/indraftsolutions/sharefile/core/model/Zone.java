package io.github.indraftsolutions.sharefile.core.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.indraftsolutions.sharefile.core.model.enums.ZoneService;
import lombok.Getter;
import lombok.Setter;

/**
 * Represents a ShareFile storage zone.
 *
 * <p>Property definitions: {@code docs/API_REFERENCE.md}, section 13.9.
 */
@Getter
@Setter
public class Zone extends ODataEntity {

  /** Creates an empty Zone instance. */
  public Zone() {}

  /** Zone name. */
  @JsonProperty("Name")
  private String name;

  /** Heartbeat tolerance in seconds. */
  @JsonProperty("HeartbeatTolerance")
  private Integer heartbeatTolerance;

  /** Zone service type. */
  @JsonProperty("ZoneServices")
  private ZoneService zoneServices;

  /** Zone secret (when requested). */
  @JsonProperty("Secret")
  private String secret;
}
