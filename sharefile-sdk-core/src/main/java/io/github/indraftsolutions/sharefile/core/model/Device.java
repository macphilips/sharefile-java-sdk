package io.github.indraftsolutions.sharefile.core.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

/**
 * Represents a device known to a ShareFile account.
 *
 * <p>Property definitions: {@code docs/API_REFERENCE.md}, section 13.10.
 */
@Getter
@Setter
public class Device extends ODataEntity {

  /** Creates an empty Device instance. */
  public Device() {}

  /** Device name. */
  @JsonProperty("DeviceName")
  private String deviceName;

  /** Device type. */
  @JsonProperty("DeviceType")
  private String deviceType;

  /** Associated user. */
  @JsonProperty("User")
  private User user;
}
