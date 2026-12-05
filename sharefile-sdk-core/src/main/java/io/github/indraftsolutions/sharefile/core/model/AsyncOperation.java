package io.github.indraftsolutions.sharefile.core.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

/**
 * Represents a server-side ShareFile asynchronous operation.
 *
 * <p>Property definitions: {@code docs/API_REFERENCE.md}, section 13.12.
 */
@Getter
@Setter
public class AsyncOperation extends ODataEntity {

  /** Creates an empty AsyncOperation instance. */
  public AsyncOperation() {}

  /** Operation state. */
  @JsonProperty("State")
  private String state;

  /** Batch identifier. */
  @JsonProperty("BatchId")
  private String batchId;

  /** Completion percentage. */
  @JsonProperty("Progress")
  private Integer progress;

  /**
   * Returns {@code true} when the operation has reached a terminal state and no further polling is
   * required.
   *
   * @return {@code true} when the operation state is terminal
   */
  public boolean isTerminal() {
    return "Completed".equals(state) || "Error".equals(state) || "Cancelled".equals(state);
  }
}
