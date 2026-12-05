package io.github.indraftsolutions.sharefile.core.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.indraftsolutions.sharefile.core.model.enums.ShareType;
import java.time.Instant;
import java.util.List;
import lombok.Getter;
import lombok.Setter;

/**
 * Represents a ShareFile share and its sharing configuration.
 *
 * <p>Property definitions: {@code docs/API_REFERENCE.md}, section 13.5.
 */
@Getter
@Setter
public class Share extends ODataEntity {

  /** Creates an empty Share instance. */
  public Share() {}

  /** {@code Send} or {@code Request}. */
  @JsonProperty("ShareType")
  private ShareType shareType;

  /** Share title. */
  @JsonProperty("Title")
  private String title;

  /** Shared items. */
  @JsonProperty("Items")
  private List<Item> items;

  /** Share recipients. */
  @JsonProperty("Recipients")
  private List<ShareAlias> recipients;

  /** Parent folder (Request shares). */
  @JsonProperty("Parent")
  private Item parent;

  /** Expiration date. */
  @JsonProperty("ExpirationDate")
  private Instant expirationDate;

  /** Login required to access. */
  @JsonProperty("RequireLogin")
  private Boolean requireLogin;

  /** User info required. */
  @JsonProperty("RequireUserInfo")
  private Boolean requireUserInfo;

  /** View-only restriction. */
  @JsonProperty("IsViewOnly")
  private Boolean isViewOnly;

  /** Tracking end date (Request). */
  @JsonProperty("TrackUntilDate")
  private Instant trackUntilDate;

  /** Reminder frequency (Request). */
  @JsonProperty("SendFrequency")
  private Integer sendFrequency;

  /** Reminder interval (Request). */
  @JsonProperty("SendInterval")
  private Integer sendInterval;

  /** Share alias ID. */
  @JsonProperty("AliasID")
  private String aliasID;
}
