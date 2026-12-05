package io.github.indraftsolutions.sharefile.core.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

/**
 * Represents a ShareFile user with account-level administrative capabilities.
 *
 * <p>Property definitions: {@code docs/API_REFERENCE.md}, section 13.4.
 */
@Getter
@Setter
public class AccountUser extends User {

  /** Creates an empty AccountUser instance. */
  public AccountUser() {}

  /** Storage quota in GB. */
  @JsonProperty("StorageQuotaLimitGB")
  private Integer storageQuotaLimitGB;

  /** Admin flag. */
  @JsonProperty("IsAdministrator")
  private Boolean isAdministrator;

  /** Folder creation permission. */
  @JsonProperty("CanCreateFolders")
  private Boolean canCreateFolders;

  /** FileBox access. */
  @JsonProperty("CanUseFileBox")
  private Boolean canUseFileBox;

  /** User management permission. */
  @JsonProperty("CanManageUsers")
  private Boolean canManageUsers;

  /** Bandwidth limit. */
  @JsonProperty("Bandwidth")
  private Integer bandwidth;
}
