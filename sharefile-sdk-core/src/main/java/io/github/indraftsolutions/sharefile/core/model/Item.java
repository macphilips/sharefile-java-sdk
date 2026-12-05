package io.github.indraftsolutions.sharefile.core.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.JsonTypeInfo.As;
import com.fasterxml.jackson.databind.annotation.JsonTypeIdResolver;
import io.github.indraftsolutions.sharefile.core.jackson.ODataTypeResolver;
import java.time.Instant;
import java.util.List;
import java.util.Set;
import lombok.Getter;
import lombok.Setter;

/**
 * Represents a ShareFile item entity, including files, folders, notes, and links.
 *
 * <p>Property definitions: {@code docs/API_REFERENCE.md}, section 13.1.
 */
@JsonTypeInfo(
    use = JsonTypeInfo.Id.CUSTOM,
    include = As.EXISTING_PROPERTY,
    property = "odata.type",
    visible = true,
    defaultImpl = Item.class)
@JsonTypeIdResolver(ODataTypeResolver.class)
@Getter
@Setter
public class Item extends ODataEntity {

  /** Creates an empty Item instance. */
  public Item() {}

  private static final Set<String> KNOWN_PREVIEW_STATUSES =
      Set.of("None", "Available", "Unavailable", "CanDocThumb");

  /** Item display name. */
  @JsonProperty("Name")
  private String name;

  /** Download file name. */
  @JsonProperty("FileName")
  private String fileName;

  /** Creating user. */
  @JsonProperty("Creator")
  private User creator;

  /** Parent container. */
  @JsonProperty("Parent")
  private Item parent;

  /** ACLs on this item. */
  @JsonProperty("AccessControls")
  private List<AccessControl> accessControls;

  /** Storage zone. */
  @JsonProperty("Zone")
  private Zone zone;

  /** Created timestamp. */
  @JsonProperty("CreationDate")
  private Instant creationDate;

  /** Last modified (recursive). */
  @JsonProperty("ProgenyEditDate")
  private Instant progenyEditDate;

  /** Last modifier user ID. */
  @JsonProperty("LastModifiedByUserID")
  private String lastModifiedByUserID;

  /** Client filesystem created date. */
  @JsonProperty("ClientCreatedDate")
  private Instant clientCreatedDate;

  /** Client filesystem modified date. */
  @JsonProperty("ClientModifiedDate")
  private Instant clientModifiedDate;

  /** Auto-deletion date. */
  @JsonProperty("ExpirationDate")
  private Instant expirationDate;

  /** Item description. */
  @JsonProperty("Description")
  private String description;

  /** Max bytes for container. */
  @JsonProperty("DiskSpaceLimit")
  private Integer diskSpaceLimit;

  /** Hidden flag. */
  @JsonProperty("IsHidden")
  private Boolean isHidden;

  /** Bandwidth cap. */
  @JsonProperty("BandwidthLimitInMB")
  private Integer bandwidthLimitInMB;

  /** Item owner. */
  @JsonProperty("Owner")
  private User owner;

  /** Containing account. */
  @JsonProperty("Account")
  private Account account;

  /** Size in kilobytes. */
  @JsonProperty("FileSizeInKB")
  private Integer fileSizeInKB;

  /** Size in bytes. */
  @JsonProperty("FileSizeBytes")
  private Long fileSizeBytes;

  /** Virtual root path. */
  @JsonProperty("Path")
  private String path;

  /** Creator first name. */
  @JsonProperty("CreatorFirstName")
  private String creatorFirstName;

  /** Creator last name. */
  @JsonProperty("CreatorLastName")
  private String creatorLastName;

  /** Days until expiration. */
  @JsonProperty("ExpirationDays")
  private Integer expirationDays;

  /** Preview availability. */
  @JsonProperty("PreviewStatus")
  private String previewStatus;

  /** Pending removal. */
  @JsonProperty("HasPendingDeletion")
  private Boolean hasPendingDeletion;

  /** Template reference. */
  @JsonProperty("AssociatedFolderTemplateID")
  private String associatedFolderTemplateID;

  /** Created from template. */
  @JsonProperty("IsTemplateOwned")
  private Boolean isTemplateOwned;

  /** Version stream ID. */
  @JsonProperty("StreamID")
  private String streamID;

  /** Has other versions. */
  @JsonProperty("HasMultipleVersions")
  private Boolean hasMultipleVersions;

  /** Pending operation. */
  @JsonProperty("HasPendingAsyncOp")
  private Boolean hasPendingAsyncOp;

  /** Custom metadata. */
  @JsonProperty("Metadata")
  private List<Metadata> itemMetadata;

  /** Favorite object. */
  @JsonProperty("Favorite")
  private Favorite favorite;

  /** Path using folder names. */
  @JsonProperty("SemanticPath")
  private String semanticPath;

  /**
   * Normalizes the preview status returned by ShareFile.
   *
   * <p>Preserves null, trims whitespace, maps an empty value to {@code None}, and maps unrecognized
   * values to {@code Unknown}.
   *
   * <p>API reference sections 13.1 and 14 list None, Available, and Unavailable. The SDK also
   * recognizes CanDocThumb; this property is represented as a String rather than an enum.
   *
   * @param previewStatus preview status
   */
  public void setPreviewStatus(String previewStatus) {
    if (previewStatus == null) {
      this.previewStatus = null;
      return;
    }

    String normalizedPreviewStatus = previewStatus.trim();
    if (normalizedPreviewStatus.isEmpty()) {
      this.previewStatus = "None";
      return;
    }

    this.previewStatus =
        KNOWN_PREVIEW_STATUSES.contains(normalizedPreviewStatus)
            ? normalizedPreviewStatus
            : "Unknown";
  }
}
