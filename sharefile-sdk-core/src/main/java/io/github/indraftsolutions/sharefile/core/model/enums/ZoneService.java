package io.github.indraftsolutions.sharefile.core.model.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/** Represents the service types exposed by a ShareFile storage zone. */
public enum ZoneService {
  /** Uses a ShareFile storage zone. */
  STORAGE_ZONE("StorageZone"),
  /** Uses a SharePoint connector. */
  SHARE_POINT("SharePoint"),
  /** Uses a network share connector. */
  NETWORK_SHARE_CONNECTOR("NetworkShareConnector");

  private final String value;

  ZoneService(String value) {
    this.value = value;
  }

  /**
   * Returns the ShareFile wire value.
   *
   * @return the value
   */
  @JsonValue
  public String getValue() {
    return value;
  }

  /**
   * Parses the case-insensitive ShareFile wire value.
   *
   * @param value value
   * @return the matching ZoneService constant
   * @throws IllegalArgumentException if the value is unknown
   */
  @JsonCreator
  public static ZoneService fromValue(String value) {
    for (ZoneService service : values()) {
      if (service.value.equalsIgnoreCase(value)) {
        return service;
      }
    }
    throw new IllegalArgumentException("Unknown ZoneService: " + value);
  }
}
