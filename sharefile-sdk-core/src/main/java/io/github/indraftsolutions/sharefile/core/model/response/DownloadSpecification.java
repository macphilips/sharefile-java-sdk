package io.github.indraftsolutions.sharefile.core.model.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

/**
 * Response payload containing ShareFile download URLs and preparation state.
 *
 * <p>See {@code docs/API_REFERENCE.md}, sections 13.13 and 3.11.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@Getter
@Setter
public class DownloadSpecification {

  /** Creates an empty DownloadSpecification instance. */
  public DownloadSpecification() {}

  /** Temporary storage URL returned when redirect is false; treat it as a secret. */
  @JsonProperty("DownloadUrl")
  private String downloadUrl;

  /** Temporary download credential; treat it as a secret. */
  @JsonProperty("DownloadToken")
  private String downloadToken;

  /** Server-reported download preparation status. */
  @JsonProperty("PrepStatus")
  private String prepStatus;
}
