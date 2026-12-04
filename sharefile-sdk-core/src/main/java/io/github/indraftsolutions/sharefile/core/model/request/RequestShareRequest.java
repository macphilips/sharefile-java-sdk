package io.github.indraftsolutions.sharefile.core.model.request;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.Instant;
import java.util.List;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;

/** Request payload for creating a ShareFile request-a-file share. */
@JsonIgnoreProperties(ignoreUnknown = true)
@Getter
@Setter
public class RequestShareRequest {

  /** Creates an empty RequestShareRequest instance. */
  public RequestShareRequest() {}

  @Getter(AccessLevel.NONE)
  @Setter(AccessLevel.NONE)
  private List<String> recipients;

  @JsonProperty("Subject")
  private String subject;

  @JsonProperty("Body")
  private String body;

  @JsonProperty("ExpirationDate")
  private Instant expirationDate;

  @JsonProperty("RequireLogin")
  private Boolean requireLogin;

  @JsonProperty("RequireUserInfo")
  private Boolean requireUserInfo;

  @Getter(AccessLevel.NONE)
  @Setter(AccessLevel.NONE)
  private String folderID;

  @JsonProperty("TrackUntilDate")
  private Instant trackUntilDate;

  @JsonProperty("SendFrequency")
  private Integer sendFrequency;

  @JsonProperty("SendInterval")
  private Integer sendInterval;

  /**
   * Returns the share type.
   *
   * @return the share type
   */
  @JsonProperty("ShareType")
  public String getShareType() {
    return "Request";
  }

  /**
   * Returns the parent.
   *
   * @return the parent
   */
  @JsonProperty("Parent")
  public ParentReference getParent() {
    if (folderID == null || folderID.isBlank()) {
      return null;
    }
    return new ParentReference(folderID);
  }

  /**
   * Returns the serialized recipients.
   *
   * @return the serialized recipients
   */
  @JsonProperty("Recipients")
  public List<ShareRecipient> getSerializedRecipients() {
    if (recipients == null) {
      return null;
    }
    return recipients.stream().map(ShareRecipient::fromEmail).toList();
  }

  /**
   * Returns the folder id.
   *
   * @return the folder id
   */
  @JsonIgnore
  public String getFolderID() {
    return folderID;
  }

  /**
   * Sets the folder id.
   *
   * @param folderID folder id
   */
  public void setFolderID(String folderID) {
    this.folderID = folderID;
  }

  /**
   * Returns the recipients.
   *
   * @return the recipients
   */
  @JsonIgnore
  public List<String> getRecipients() {
    return recipients;
  }

  /**
   * Sets the recipients.
   *
   * @param recipients recipients
   */
  public void setRecipients(List<String> recipients) {
    this.recipients = recipients;
  }

  /**
   * Minimal parent reference shape required by request-share creation.
   *
   * @param id referenced entity ID
   */
  public record ParentReference(@JsonProperty("Id") String id) {}
}
