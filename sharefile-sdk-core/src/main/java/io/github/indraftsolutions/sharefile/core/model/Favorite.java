package io.github.indraftsolutions.sharefile.core.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.Instant;
import lombok.Getter;
import lombok.Setter;

/**
 * Represents a favorite item entry for a ShareFile user.
 *
 * <p>See {@code docs/API_REFERENCE.md}, sections 13.13.
 */
@Getter
@Setter
public class Favorite extends ODataEntity {

  /** Creates an empty Favorite instance. */
  public Favorite() {}

  /** Favorited item. */
  @JsonProperty("Item")
  private Item item;

  /** Timestamp when the favorite was created. */
  @JsonProperty("CreationDate")
  private Instant creationDate;
}
