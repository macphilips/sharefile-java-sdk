package io.github.indraftsolutions.sharefile.core.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

/**
 * Represents a ShareFile share recipient or alias entry.
 *
 * <p>See {@code docs/API_REFERENCE.md}, sections 13.13.
 */
@Getter
@Setter
public class ShareAlias extends ODataEntity {

  /** Creates an empty ShareAlias instance. */
  public ShareAlias() {}

  /** Recipient email address. */
  @JsonProperty("Email")
  private String email;

  /** Recipient first name. */
  @JsonProperty("FirstName")
  private String firstName;

  /** Recipient last name. */
  @JsonProperty("LastName")
  private String lastName;

  /** Recipient company. */
  @JsonProperty("Company")
  private String company;

  /** Recipient download count. */
  @JsonProperty("DownloadCount")
  private Integer downloadCount;
}
