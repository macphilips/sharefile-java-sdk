package io.github.indraftsolutions.sharefile.core.model.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/** Represents the ShareFile upload methods available for a transfer. */
public enum UploadMethod {
  /** Uses the standard upload method. */
  STANDARD("Standard"),
  /** Uses the streamed upload method. */
  STREAMED("Streamed"),
  /** Uses the threaded upload method. */
  THREADED("Threaded");

  private final String value;

  UploadMethod(String value) {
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
   * @return the matching UploadMethod constant
   * @throws IllegalArgumentException if the value is unknown
   */
  @JsonCreator
  public static UploadMethod fromValue(String value) {
    for (UploadMethod method : values()) {
      if (method.value.equalsIgnoreCase(value)) {
        return method;
      }
    }
    throw new IllegalArgumentException("Unknown UploadMethod: " + value);
  }
}
