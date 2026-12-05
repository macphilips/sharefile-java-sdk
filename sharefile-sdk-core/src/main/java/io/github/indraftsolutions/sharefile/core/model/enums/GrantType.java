package io.github.indraftsolutions.sharefile.core.model.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/** Represents the OAuth grant types supported by the SDK. */
public enum GrantType {
  /** Exchanges an authorization code for tokens. */
  AUTHORIZATION_CODE("authorization_code"),
  /** Uses the legacy username and password grant. */
  PASSWORD("password"),
  /** Refreshes tokens using a refresh token. */
  REFRESH_TOKEN("refresh_token");

  private final String value;

  GrantType(String value) {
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
   * Parses the exact, case-sensitive OAuth grant value from API reference section 14.
   *
   * @param value value
   * @return the matching GrantType constant
   * @throws IllegalArgumentException if the value is unknown
   */
  @JsonCreator
  public static GrantType fromValue(String value) {
    for (GrantType type : values()) {
      if (type.value.equals(value)) {
        return type;
      }
    }
    throw new IllegalArgumentException("Unknown GrantType: " + value);
  }
}
