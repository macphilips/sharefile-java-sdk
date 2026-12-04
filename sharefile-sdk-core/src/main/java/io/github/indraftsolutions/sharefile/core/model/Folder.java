package io.github.indraftsolutions.sharefile.core.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.indraftsolutions.sharefile.core.model.response.ItemInfo;
import io.github.indraftsolutions.sharefile.core.model.response.Redirection;
import java.util.List;
import lombok.Getter;
import lombok.Setter;

/** Represents a ShareFile folder item and its folder-specific metadata. */
@Getter
@Setter
public class Folder extends Item {

  /** Creates an empty Folder instance. */
  public Folder() {}

  @JsonProperty("FileCount")
  private Integer fileCount;

  @JsonProperty("Children")
  private List<Item> children;

  @JsonProperty("HasRemoteChildren")
  private Boolean hasRemoteChildren;

  @JsonProperty("Info")
  private ItemInfo info;

  @JsonProperty("Redirection")
  private Redirection redirection;
}
