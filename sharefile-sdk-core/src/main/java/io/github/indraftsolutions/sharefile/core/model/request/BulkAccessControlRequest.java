package io.github.indraftsolutions.sharefile.core.model.request;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.indraftsolutions.sharefile.core.model.AccessControl;
import java.util.List;

/** Request payload for applying access-control changes to multiple ShareFile principals. */
@JsonIgnoreProperties(ignoreUnknown = true)
public class BulkAccessControlRequest {

  /** Creates an empty BulkAccessControlRequest instance. */
  public BulkAccessControlRequest() {}

  private List<AccessControl> accessControls;
  private Boolean notifyUser;
  private String notifyMessage;
  private Boolean recursive;
  private List<AccessControlParam> accessControlParams;

  /**
   * Returns the serialized access control params.
   *
   * @return the serialized access control params
   */
  @JsonProperty("AccessControlParams")
  public List<AccessControlParam> getSerializedAccessControlParams() {
    if (accessControlParams != null) {
      return accessControlParams;
    }
    if (accessControls == null) {
      return null;
    }
    return accessControls.stream()
        .map(accessControl -> new AccessControlParam(accessControl, notifyUser, recursive))
        .toList();
  }

  /**
   * Sets the access control params.
   *
   * @param accessControlParams access control params
   */
  public void setAccessControlParams(List<AccessControlParam> accessControlParams) {
    this.accessControlParams = accessControlParams;
  }

  /**
   * Returns the access control params.
   *
   * @return the access control params
   */
  @JsonIgnore
  public List<AccessControlParam> getAccessControlParams() {
    return accessControlParams;
  }

  /**
   * Returns the access controls.
   *
   * @return the access controls
   */
  @JsonIgnore
  public List<AccessControl> getAccessControls() {
    return accessControls;
  }

  /**
   * Sets the access controls.
   *
   * @param accessControls access controls
   */
  public void setAccessControls(List<AccessControl> accessControls) {
    this.accessControls = accessControls;
  }

  /**
   * Returns whether users should be notified.
   *
   * @return whether users should be notified
   */
  @JsonIgnore
  public Boolean getNotifyUser() {
    return notifyUser;
  }

  /**
   * Sets whether users should be notified.
   *
   * @param notifyUser whether to notify the affected user
   */
  public void setNotifyUser(Boolean notifyUser) {
    this.notifyUser = notifyUser;
  }

  /**
   * Returns the notification message.
   *
   * @return the notification message
   */
  @JsonProperty("NotifyMessage")
  public String getNotifyMessage() {
    return notifyMessage;
  }

  /**
   * Sets the notification message.
   *
   * @param notifyMessage notify message
   */
  public void setNotifyMessage(String notifyMessage) {
    this.notifyMessage = notifyMessage;
  }

  /**
   * Returns whether changes apply recursively.
   *
   * @return whether changes apply recursively
   */
  @JsonIgnore
  public Boolean getRecursive() {
    return recursive;
  }

  /**
   * Sets whether changes apply recursively.
   *
   * @param recursive whether to apply to descendants
   */
  public void setRecursive(Boolean recursive) {
    this.recursive = recursive;
  }

  /**
   * Per-entry access-control payload used by BulkSet endpoints.
   *
   * @param accessControl access-control entry
   * @param notifyUser whether to notify the affected user
   * @param recursive whether to apply to descendants
   */
  public record AccessControlParam(
      @JsonProperty("AccessControl") AccessControl accessControl,
      @JsonProperty("NotifyUser") Boolean notifyUser,
      @JsonProperty("Recursive") Boolean recursive) {}
}
