package io.github.indraftsolutions.sharefile.core.model.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.indraftsolutions.sharefile.core.model.enums.UploadMethod;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response payload containing ShareFile upload endpoints and resume metadata.
 *
 * <p>See {@code docs/API_REFERENCE.md}, sections 13.13 and 3.41.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@Getter
@Setter
@ToString
public class UploadSpecification {

  /** Creates an empty UploadSpecification instance. */
  public UploadSpecification() {}

  /** Negotiated upload method. */
  @JsonProperty("Method")
  private UploadMethod method;

  /** Temporary endpoint for uploading file bytes; treat this URL as a secret. */
  @JsonProperty("ChunkUri")
  private String chunkUri;

  /** Whether this specification resumes an earlier upload. */
  @JsonProperty("IsResume")
  private Boolean isResume;

  /** Server-provided chunk index for resuming the upload. */
  @JsonProperty("ResumeIndex")
  private Long resumeIndex;

  /** Server-provided byte offset for resuming the upload. */
  @JsonProperty("ResumeOffset")
  private Long resumeOffset;

  /** Server-provided hash for validating the resumed file. */
  @JsonProperty("ResumeFileHash")
  private String resumeFileHash;

  /**
   * Temporary finalization endpoint used when required by the upload method; treat it as a secret.
   */
  @JsonProperty("FinishUri")
  private String finishUri;
}
