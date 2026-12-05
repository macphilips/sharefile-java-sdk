package io.github.indraftsolutions.sharefile.core.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

/**
 * Represents a metadata entry associated with a ShareFile entity.
 *
 * <p>See {@code docs/API_REFERENCE.md}, sections 13.13.
 */
@Getter
@Setter
public class Metadata extends ODataEntity {

  /** Creates an empty Metadata instance. */
  public Metadata() {}

  /** Custom metadata name. */
  @JsonProperty("Name")
  private String name;

  /** Custom metadata value. */
  @JsonProperty("Value")
  private String value;

  /** Whether the metadata is public. */
  @JsonProperty("IsPublic")
  private Boolean isPublic;
}
