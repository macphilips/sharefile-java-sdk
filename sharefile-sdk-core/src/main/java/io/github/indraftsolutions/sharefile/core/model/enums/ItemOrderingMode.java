package io.github.indraftsolutions.sharefile.core.model.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/** Represents ShareFile item ordering modes. */
public enum ItemOrderingMode {
  /** Places folders before other items. */
  FOLDERS_FIRST("FoldersFirst"),
  /** Sorts dates in descending order. */
  DATE_DESC("DateDesc"),
  /** Sorts dates in ascending order. */
  DATE_ASC("DateAsc"),
  /** Sorts names in ascending order. */
  NAME_ASC("NameAsc"),
  /** Sorts names in descending order. */
  NAME_DESC("NameDesc");

  private final String value;

  ItemOrderingMode(String value) {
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
   * @return the matching ItemOrderingMode constant
   * @throws IllegalArgumentException if the value is unknown
   */
  @JsonCreator
  public static ItemOrderingMode fromValue(String value) {
    for (ItemOrderingMode mode : values()) {
      if (mode.value.equalsIgnoreCase(value)) {
        return mode;
      }
    }
    throw new IllegalArgumentException("Unknown ItemOrderingMode: " + value);
  }
}
