package io.github.indraftsolutions.sharefile.core.model.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/** Represents ShareFile data-loss-prevention scan status values. */
public enum DlpStatus {
  /** The item has not been scanned. */
  UNSCANNED("Unscanned"),
  /** The item passed the scan. */
  SCANNED_OK("ScannedOK"),
  /** The scan rejected the item. */
  SCANNED_REJECTED("ScannedRejected");

  private final String value;

  DlpStatus(String value) {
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
   * @return the matching DlpStatus constant
   * @throws IllegalArgumentException if the value is unknown
   */
  @JsonCreator
  public static DlpStatus fromValue(String value) {
    for (DlpStatus status : values()) {
      if (status.value.equalsIgnoreCase(value)) {
        return status;
      }
    }
    throw new IllegalArgumentException("Unknown DlpStatus: " + value);
  }
}
