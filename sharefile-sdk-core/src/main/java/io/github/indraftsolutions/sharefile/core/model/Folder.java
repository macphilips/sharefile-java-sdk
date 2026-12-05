package io.github.indraftsolutions.sharefile.core.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.indraftsolutions.sharefile.core.model.response.ItemInfo;
import io.github.indraftsolutions.sharefile.core.model.response.Redirection;
import java.util.List;
import lombok.Getter;
import lombok.Setter;

/**
 * Represents a ShareFile folder item and its folder-specific metadata.
 *
 * <p>Property definitions: {@code docs/API_REFERENCE.md}, section 13.2.
 */
@Getter
@Setter
public class Folder extends Item {

  /** Creates an empty Folder instance. */
  public Folder() {}

  /** Child item count (including sub-folders). */
  @JsonProperty("FileCount")
  private Integer fileCount;

  /** Child items. */
  @JsonProperty("Children")
  private List<Item> children;

  /** Children on remote endpoint. */
  @JsonProperty("HasRemoteChildren")
  private Boolean hasRemoteChildren;

  /** Effective access control permissions. */
  @JsonProperty("Info")
  private ItemInfo info;

  /** Redirection endpoint. */
  @JsonProperty("Redirection")
  private Redirection redirection;
}
