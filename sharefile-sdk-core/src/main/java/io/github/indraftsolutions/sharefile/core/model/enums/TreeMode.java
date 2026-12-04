package io.github.indraftsolutions.sharefile.core.model.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/** Represents ShareFile tree-operation modes for copy, move, and manage workflows. */
public enum TreeMode {
  /** Uses the copy tree mode. */
  COPY("Copy"),
  /** Uses the move tree mode. */
  MOVE("Move"),
  /** Uses the manage tree mode. */
  MANAGE("Manage");

  private final String value;

  TreeMode(String value) {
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
   * @return the matching TreeMode constant
   * @throws IllegalArgumentException if the value is unknown
   */
  @JsonCreator
  public static TreeMode fromValue(String value) {
    for (TreeMode mode : values()) {
      if (mode.value.equalsIgnoreCase(value)) {
        return mode;
      }
    }
    throw new IllegalArgumentException("Unknown TreeMode: " + value);
  }
}
