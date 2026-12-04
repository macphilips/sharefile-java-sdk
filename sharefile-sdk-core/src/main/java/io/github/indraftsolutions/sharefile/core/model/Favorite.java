package io.github.indraftsolutions.sharefile.core.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.Instant;
import lombok.Getter;
import lombok.Setter;

/** Represents a favorite item entry for a ShareFile user. */
@Getter
@Setter
public class Favorite extends ODataEntity {

  /** Creates an empty Favorite instance. */
  public Favorite() {}

  @JsonProperty("Item")
  private Item item;

  @JsonProperty("CreationDate")
  private Instant creationDate;
}
