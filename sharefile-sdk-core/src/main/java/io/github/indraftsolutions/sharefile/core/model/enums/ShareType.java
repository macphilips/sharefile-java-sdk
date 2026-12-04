package io.github.indraftsolutions.sharefile.core.model.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/** Represents the supported ShareFile share types. */
public enum ShareType {
  /** Shares existing items with recipients. */
  SEND("Send"),
  /** Requests uploads from recipients. */
  REQUEST("Request");

  private final String value;

  ShareType(String value) {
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
   * @return the matching ShareType constant
   * @throws IllegalArgumentException if the value is unknown
   */
  @JsonCreator
  public static ShareType fromValue(String value) {
    for (ShareType type : values()) {
      if (type.value.equalsIgnoreCase(value)) {
        return type;
      }
    }
    throw new IllegalArgumentException("Unknown ShareType: " + value);
  }
}
