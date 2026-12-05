package io.github.indraftsolutions.sharefile.client;

import com.fasterxml.jackson.core.type.TypeReference;
import io.github.indraftsolutions.sharefile.client.retry.RetryPolicy;
import io.github.indraftsolutions.sharefile.core.model.Contact;
import io.github.indraftsolutions.sharefile.core.model.Item;
import io.github.indraftsolutions.sharefile.core.model.ODataFeed;
import io.github.indraftsolutions.sharefile.core.model.Share;
import io.github.indraftsolutions.sharefile.core.model.request.RequestShareRequest;
import io.github.indraftsolutions.sharefile.core.model.request.SendShareRequest;
import io.github.indraftsolutions.sharefile.core.model.request.ShareNotificationRequest;
import io.github.indraftsolutions.sharefile.core.model.response.DownloadSpecification;
import io.github.indraftsolutions.sharefile.core.odata.ODataQuery;
import java.util.Map;
import java.util.Objects;

/** Explicit ShareFile resource client for {@code /Shares} endpoints. */
public final class SharesClient {

  private static final TypeReference<ODataFeed<Share>> SHARE_FEED_TYPE = new TypeReference<>() {};
  private static final TypeReference<ODataFeed<Contact>> CONTACT_FEED_TYPE =
      new TypeReference<>() {};
  private static final TypeReference<ODataFeed<Item>> ITEM_FEED_TYPE = new TypeReference<>() {};

  private final ResourceRequestExecutor executor;

  SharesClient(ResourceRequestExecutor executor) {
    this.executor = Objects.requireNonNull(executor, "executor must not be null");
  }

  SharesClient(ShareFileHttpClient httpClient) {
    this(new ResourceRequestExecutor(httpClient, "/Shares"));
  }

  /**
   * Retrieves a share by identifier with no additional query options.
   *
   * <p>API reference section 5.2: {@code GET /sf/v3/Shares({id})}.
   *
   * <p>The API default is {@code includeExpired=false}; this SDK overload does not override it.
   *
   * <pre>{@code
   * Share share = client.shares().getById("share-1");
   * }</pre>
   *
   * @param id share identifier
   * @return resolved share
   */
  public Share getById(String id) {
    return getById(id, ODataQuery.empty());
  }

  /**
   * Retrieves a share by identifier using OData query options.
   *
   * <p>API reference section 5.2: {@code GET /sf/v3/Shares({id})}.
   *
   * <p>The API default is {@code includeExpired=false}; this SDK overload does not override it.
   *
   * <pre>{@code
   * Share share =
   *     client.shares().getById("share-1", ODataQuery.builder().expand("Items").build());
   * }</pre>
   *
   * @param id share identifier
   * @param query OData query options
   * @return resolved share
   */
  public Share getById(String id, ODataQuery query) {
    return executor.get(executor.entityUri(id), query, Share.class);
  }

  /**
   * Lists shares with no additional query options.
   *
   * <p>API reference section 5.1: {@code GET /sf/v3/Shares}.
   *
   * <p>The API default is {@code includeExpired=true}; this SDK overload does not override it.
   *
   * <pre>{@code
   * ODataFeed<Share> shares = client.shares().list();
   * }</pre>
   *
   * @return feed of shares
   */
  public ODataFeed<Share> list() {
    return list(ODataQuery.empty());
  }

  /**
   * Lists shares using OData query options.
   *
   * <p>API reference section 5.1: {@code GET /sf/v3/Shares}.
   *
   * <p>The API default is {@code includeExpired=true}; this SDK overload does not override it.
   *
   * @param query OData query options
   * @return feed of shares
   */
  public ODataFeed<Share> list(ODataQuery query) {
    return executor.getCollection(executor.collectionUri(), query, SHARE_FEED_TYPE);
  }

  /**
   * Creates a send-style share.
   *
   * <p>API reference section 5.13: {@code POST /sf/v3/Shares}.
   *
   * <pre>{@code
   * Share share = client.shares().createSendShare(request);
   * }</pre>
   *
   * @param request send share request payload
   * @return created share
   */
  public Share createSendShare(SendShareRequest request) {
    return createSendShare(request, RetryPolicy.DEFAULT);
  }

  /**
   * Creates a send-style share with an explicit retry policy.
   *
   * <p>API reference section 5.13: {@code POST /sf/v3/Shares}.
   *
   * <pre>{@code
   * Share share = client.shares().createSendShare(request, RetryPolicy.retryOnServerError(1));
   * }</pre>
   *
   * @param request send share request payload
   * @param policy retry policy to apply to the request
   * @return created share
   */
  public Share createSendShare(SendShareRequest request, RetryPolicy policy) {
    return executor.post(executor.collectionUri(), request, Share.class, policy);
  }

  /**
   * Creates a request-style share.
   *
   * <p>API reference section 5.13: {@code POST /sf/v3/Shares}.
   *
   * <pre>{@code
   * Share share = client.shares().createRequestShare(request);
   * }</pre>
   *
   * @param request request share payload
   * @return created share
   */
  public Share createRequestShare(RequestShareRequest request) {
    return createRequestShare(request, RetryPolicy.DEFAULT);
  }

  /**
   * Creates a request-style share with an explicit retry policy.
   *
   * <p>API reference section 5.13: {@code POST /sf/v3/Shares}.
   *
   * <pre>{@code
   * Share share = client.shares().createRequestShare(request, RetryPolicy.retryOnServerError(1));
   * }</pre>
   *
   * @param request request share payload
   * @param policy retry policy to apply to the request
   * @return created share
   */
  public Share createRequestShare(RequestShareRequest request, RetryPolicy policy) {
    return executor.post(executor.collectionUri(), request, Share.class, policy);
  }

  /**
   * Updates an existing share.
   *
   * <p>API reference section 5.14: {@code PATCH /sf/v3/Shares({id})}.
   *
   * <pre>{@code
   * Share updated = client.shares().update("share-1", share);
   * }</pre>
   *
   * @param id share identifier
   * @param share partial or full share payload
   * @return updated share
   */
  public Share update(String id, Share share) {
    return update(id, share, RetryPolicy.DEFAULT);
  }

  /**
   * Updates an existing share with an explicit retry policy.
   *
   * <p>API reference section 5.14: {@code PATCH /sf/v3/Shares({id})}.
   *
   * <pre>{@code
   * Share updated = client.shares().update("share-1", share, RetryPolicy.retryOnServerError(1));
   * }</pre>
   *
   * @param id share identifier
   * @param share partial or full share payload
   * @param policy retry policy to apply to the request
   * @return updated share
   */
  public Share update(String id, Share share, RetryPolicy policy) {
    return executor.patch(executor.entityUri(id), share, Share.class, policy);
  }

  /**
   * Deletes a share.
   *
   * <p>API reference section 5.15: {@code DELETE /sf/v3/Shares({id})}.
   *
   * <pre>{@code
   * client.shares().delete("share-1");
   * }</pre>
   *
   * @param id share identifier
   */
  public void delete(String id) {
    executor.delete(executor.entityUri(id));
  }

  /**
   * Lists shares owned by or associated with a user.
   *
   * <p>SDK extension from TECH_SPEC section 6.8: requests {@code GET
   * /sf/v3/Users({userId})/Shares}. This endpoint is not documented in API_REFERENCE.md and
   * requires verification.
   *
   * <pre>{@code
   * ODataFeed<Share> shares = client.shares().getByUser("user-1");
   * }</pre>
   *
   * @param userId user identifier
   * @return feed of shares for the user
   */
  public ODataFeed<Share> getByUser(String userId) {
    return executor.getCollection(
        executor.relativeUri("/Users(" + userId + ")/Shares"), ODataQuery.empty(), SHARE_FEED_TYPE);
  }

  /**
   * Lists the recipients attached to a share.
   *
   * <p>API reference section 5.3: {@code GET /sf/v3/Shares({id})/Recipients}.
   *
   * <p>The reference returns ShareAlias entities. This SDK exposes them as Contact objects, so
   * alias-specific properties such as DownloadCount are not available through this method.
   *
   * <pre>{@code
   * ODataFeed<Contact> recipients = client.shares().getRecipients("share-1");
   * }</pre>
   *
   * @param shareId share identifier
   * @return feed of recipients
   */
  public ODataFeed<Contact> getRecipients(String shareId) {
    return executor.getCollection(
        executor.entityActionUri(shareId, "Recipients"), ODataQuery.empty(), CONTACT_FEED_TYPE);
  }

  /**
   * Sends a notification for an existing share.
   *
   * <p>The SDK sends {@code POST /sf/v3/Shares({shareId})/Notify}, as specified in TECH_SPEC
   * section 6.8. API reference section 5.21 documents {@code POST /sf/v3/Shares/Resend} for
   * resending share email; it does not document Notify. This mapping requires verification.
   *
   * <pre>{@code
   * client.shares().sendNotification("share-1", request);
   * }</pre>
   *
   * @param shareId share identifier
   * @param request notification request payload
   */
  public void sendNotification(String shareId, ShareNotificationRequest request) {
    sendNotification(shareId, request, RetryPolicy.DEFAULT);
  }

  /**
   * Sends a notification for an existing share with an explicit retry policy.
   *
   * <p>The SDK sends {@code POST /sf/v3/Shares({shareId})/Notify}, as specified in TECH_SPEC
   * section 6.8. API reference section 5.21 documents {@code POST /sf/v3/Shares/Resend} for
   * resending share email; it does not document Notify. This mapping requires verification.
   *
   * <pre>{@code
   * client.shares().sendNotification("share-1", request, RetryPolicy.retryOnServerError(1));
   * }</pre>
   *
   * @param shareId share identifier
   * @param request notification request payload
   * @param policy retry policy to apply to the request
   */
  public void sendNotification(
      String shareId, ShareNotificationRequest request, RetryPolicy policy) {
    executor.post(executor.entityActionUri(shareId, "Notify"), request, Void.class, policy);
  }

  /**
   * Lists the items attached to a share.
   *
   * <p>API reference section 5.6: {@code GET /sf/v3/Shares({id})/Items}.
   *
   * <pre>{@code
   * ODataFeed<Item> items = client.shares().getItems("share-1");
   * }</pre>
   *
   * @param shareId share identifier
   * @return feed of items in the share
   */
  public ODataFeed<Item> getItems(String shareId) {
    return executor.getCollection(
        executor.entityActionUri(shareId, "Items"), ODataQuery.empty(), ITEM_FEED_TYPE);
  }

  /**
   * Resolves the download specification for all items in a share.
   *
   * <p>API reference section 5.10: {@code GET /sf/v3/Shares({shareId})/Download}.
   *
   * <p>Requests {@code redirect=false} to obtain JSON instead of following the API redirect. This
   * resolves a temporary URL; it does not download file bytes. Treat that URL as a secret.
   *
   * <pre>{@code
   * DownloadSpecification spec = client.shares().downloadItems("share-1");
   * }</pre>
   *
   * @param shareId share identifier
   * @return download specification with resolved URL information
   */
  public DownloadSpecification downloadItems(String shareId) {
    return executor.get(
        executor.uriWithParams(
            executor.entityActionUri(shareId, "Download"), Map.of("redirect", "false")),
        ODataQuery.empty(),
        DownloadSpecification.class);
  }
}
