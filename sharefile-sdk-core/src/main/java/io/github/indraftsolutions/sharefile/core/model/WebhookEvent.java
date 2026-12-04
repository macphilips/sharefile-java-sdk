package io.github.indraftsolutions.sharefile.core.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

/** Represents a webhook event subscription entry. */
@Getter
@Setter
public class WebhookEvent {

  /** Creates an empty WebhookEvent instance. */
  public WebhookEvent() {}

  @JsonProperty("ResourceType")
  private String resourceType;

  @JsonProperty("OperationName")
  private String operationName;
}
