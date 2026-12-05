package io.github.indraftsolutions.sharefile.core.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.indraftsolutions.sharefile.core.model.response.SubscriptionContext;
import java.util.List;
import lombok.Getter;
import lombok.Setter;

/**
 * Represents a ShareFile webhook subscription.
 *
 * <p>Property definitions: {@code docs/API_REFERENCE.md}, section 13.11.
 */
@Getter
@Setter
public class WebhookSubscription extends ODataEntity {

  /** Creates an empty WebhookSubscription instance. */
  public WebhookSubscription() {}

  /** Resource type and ID. */
  @JsonProperty("SubscriptionContext")
  private SubscriptionContext subscriptionContext;

  /** Callback URL. */
  @JsonProperty("WebhookUrl")
  private String webhookUrl;

  /** Subscribed events. */
  @JsonProperty("Events")
  private List<WebhookEvent> events;
}
