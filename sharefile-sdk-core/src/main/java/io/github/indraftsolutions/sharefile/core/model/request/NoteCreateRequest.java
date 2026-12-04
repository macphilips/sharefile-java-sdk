package io.github.indraftsolutions.sharefile.core.model.request;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

/** Request payload for creating a ShareFile note item. */
@JsonIgnoreProperties(ignoreUnknown = true)
@Getter
@Setter
public class NoteCreateRequest {

  /** Creates an empty NoteCreateRequest instance. */
  public NoteCreateRequest() {}

  @JsonProperty("Name")
  private String name;

  @JsonProperty("Description")
  private String description;
}
