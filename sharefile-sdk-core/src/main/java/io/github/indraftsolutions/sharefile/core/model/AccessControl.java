package io.github.indraftsolutions.sharefile.core.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

/**
 * Represents access-control permissions granted to a ShareFile principal for an item.
 *
 * <p>Property definitions: {@code docs/API_REFERENCE.md}, section 13.8.
 */
@Getter
@Setter
public class AccessControl extends ODataEntity {

  /** Creates an empty AccessControl instance. */
  public AccessControl() {}

  /** The user or group. */
  @JsonProperty("Principal")
  private ODataEntity principal;

  /** Upload permission. */
  @JsonProperty("CanUpload")
  private Boolean canUpload;

  /** Download permission. */
  @JsonProperty("CanDownload")
  private Boolean canDownload;

  /** View permission. */
  @JsonProperty("CanView")
  private Boolean canView;

  /** Delete permission. */
  @JsonProperty("CanDelete")
  private Boolean canDelete;

  /** Permission management. */
  @JsonProperty("CanManagePermissions")
  private Boolean canManagePermissions;
}
