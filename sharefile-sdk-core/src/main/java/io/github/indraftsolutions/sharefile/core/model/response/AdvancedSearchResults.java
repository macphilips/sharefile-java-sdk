package io.github.indraftsolutions.sharefile.core.model.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.indraftsolutions.sharefile.core.model.Item;
import java.util.List;
import lombok.Getter;
import lombok.Setter;

/** Response payload for ShareFile advanced-search results. */
@JsonIgnoreProperties(ignoreUnknown = true)
@Getter
@Setter
public class AdvancedSearchResults {

  /** Creates an empty AdvancedSearchResults instance. */
  public AdvancedSearchResults() {}

  @JsonProperty("Results")
  private List<Item> results;

  @JsonProperty("TotalCount")
  private Integer totalCount;

  @JsonProperty("PartialResults")
  private Boolean partialResults;

  @JsonProperty("TimedOut")
  private Boolean timedOut;
}
