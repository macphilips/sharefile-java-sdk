package io.github.indraftsolutions.sharefile.core.model.request;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.Getter;
import lombok.Setter;

/** Request payload for sending notifications about an existing ShareFile share. */
@JsonIgnoreProperties(ignoreUnknown = true)
@Getter
@Setter
public class ShareNotificationRequest {

  /** Creates an empty ShareNotificationRequest instance. */
  public ShareNotificationRequest() {}

  @JsonProperty("Recipients")
  private List<String> recipients;

  @JsonProperty("Subject")
  private String subject;

  @JsonProperty("Body")
  private String body;
}
