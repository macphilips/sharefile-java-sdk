package io.github.indraftsolutions.sharefile.client;

import com.fasterxml.jackson.core.type.TypeReference;
import io.github.indraftsolutions.sharefile.client.retry.RetryPolicy;
import io.github.indraftsolutions.sharefile.core.exception.ShareFileNotFoundException;
import io.github.indraftsolutions.sharefile.core.model.Group;
import io.github.indraftsolutions.sharefile.core.model.Item;
import io.github.indraftsolutions.sharefile.core.model.ODataFeed;
import io.github.indraftsolutions.sharefile.core.model.OperationResult;
import io.github.indraftsolutions.sharefile.core.model.User;
import io.github.indraftsolutions.sharefile.core.model.response.UserPreferences;
import io.github.indraftsolutions.sharefile.core.model.response.UserSecurity;
import io.github.indraftsolutions.sharefile.core.odata.Filter;
import io.github.indraftsolutions.sharefile.core.odata.ODataQuery;
import java.util.Objects;

/** Explicit ShareFile resource client for {@code /Users} endpoints. */
public final class UsersClient {

  private static final TypeReference<ODataFeed<User>> USER_FEED_TYPE = new TypeReference<>() {};
  private static final TypeReference<ODataFeed<Group>> GROUP_FEED_TYPE = new TypeReference<>() {};
  private static final TypeReference<ODataFeed<Item>> ITEM_FEED_TYPE = new TypeReference<>() {};

  private final ResourceRequestExecutor executor;

  UsersClient(ResourceRequestExecutor executor) {
    this.executor = Objects.requireNonNull(executor, "executor must not be null");
  }

  UsersClient(ShareFileHttpClient httpClient) {
    this(new ResourceRequestExecutor(httpClient, "/Users"));
  }

  /**
   * Retrieves a user by identifier with no additional query options.
   *
   * <p>API reference section 4.2: {@code GET /sf/v3/Users({id})}.
   *
   * <pre>{@code
   * User user = client.users().getById("user-1");
   * }</pre>
   *
   * @param id user identifier
   * @return resolved user
   */
  public User getById(String id) {
    return getById(id, ODataQuery.empty());
  }

  /**
   * Retrieves a user by identifier using OData query options.
   *
   * <p>API reference section 4.2: {@code GET /sf/v3/Users({id})}.
   *
   * <pre>{@code
   * User user = client.users().getById("user-1", ODataQuery.builder().expand("Preferences").build());
   * }</pre>
   *
   * @param id user identifier
   * @param query OData query options
   * @return resolved user
   */
  public User getById(String id, ODataQuery query) {
    return executor.get(executor.entityUri(id), query, User.class);
  }

  /**
   * Lists users with no additional query options.
   *
   * <p>SDK extension: expects a feed from {@code GET /sf/v3/Users}. API reference section 4.1
   * documents a single current User for this URL, so collection behavior requires verification.
   *
   * <pre>{@code
   * ODataFeed<User> users = client.users().list();
   * }</pre>
   *
   * @return feed of users
   */
  public ODataFeed<User> list() {
    return list(ODataQuery.empty());
  }

  /**
   * Lists users using OData query options.
   *
   * <p>SDK extension: expects a feed from {@code GET /sf/v3/Users}. API reference section 4.1
   * documents a single current User for this URL, so collection behavior requires verification.
   *
   * @param query OData query options
   * @return feed of users
   */
  public ODataFeed<User> list(ODataQuery query) {
    return executor.getCollection(executor.collectionUri(), query, USER_FEED_TYPE);
  }

  /**
   * Retrieves the currently authenticated user.
   *
   * <p>API reference section 4.1: {@code GET /sf/v3/Users}.
   *
   * <pre>{@code
   * User me = client.users().getCurrentUser();
   * }</pre>
   *
   * @return current authenticated user
   */
  public User getCurrentUser() {
    return executor.get(executor.collectionUri(), ODataQuery.empty(), User.class);
  }

  /**
   * Looks up a user by email address using a filtered users feed.
   *
   * <p>The SDK uses {@code GET /sf/v3/Users} with {@code $filter=Email eq ...} and {@code $top=1},
   * as specified in TECH_SPEC section 6.8. API reference section 4.3 instead documents {@code GET
   * /sf/v3/Users?emailaddress={email}}, returning a single User. These request and response
   * mappings differ and require verification.
   *
   * <pre>{@code
   * User user = client.users().getByEmail("user@example.com");
   * }</pre>
   *
   * @param email user email address
   * @return first matching user
   * @throws ShareFileNotFoundException if no user matches the supplied email
   */
  public User getByEmail(String email) {
    ODataFeed<User> feed =
        list(ODataQuery.builder().filter(Filter.eq("Email", email)).top(1).build());
    if (feed.getItems().isEmpty()) {
      throw new ShareFileNotFoundException(
          "NotFound", "No ShareFile user found for email: " + email, null, "GET", "/Users");
    }
    return feed.getItems().get(0);
  }

  /**
   * Creates a new user.
   *
   * <p>API reference section 4.4: {@code POST /sf/v3/Users}.
   *
   * <pre>{@code
   * User created = client.users().create(user);
   * }</pre>
   *
   * @param user user payload
   * @return created user
   */
  public User create(User user) {
    return create(user, RetryPolicy.DEFAULT);
  }

  /**
   * Creates a new user with an explicit retry policy.
   *
   * <p>API reference section 4.4: {@code POST /sf/v3/Users}.
   *
   * <pre>{@code
   * User created = client.users().create(user, RetryPolicy.retryOnServerError(1));
   * }</pre>
   *
   * @param user user payload
   * @param policy retry policy to apply to the request
   * @return created user
   */
  public User create(User user, RetryPolicy policy) {
    return executor.post(executor.collectionUri(), user, User.class, policy);
  }

  /**
   * Updates an existing user.
   *
   * <p>API reference section 4.7: {@code PATCH /sf/v3/Users({id})}.
   *
   * <p>The reference describes a modified User response. The SDK wraps it in {@link
   * OperationResult}; the reference does not specify an async trigger for this endpoint.
   *
   * <pre>{@code
   * OperationResult<User> updated = client.users().update("user-1", user);
   * }</pre>
   *
   * @param id user identifier
   * @param user partial or full user payload
   * @return operation result wrapping the response; the reference documents a modified user
   */
  public OperationResult<User> update(String id, User user) {
    return update(id, user, RetryPolicy.DEFAULT);
  }

  /**
   * Updates an existing user with an explicit retry policy.
   *
   * <p>API reference section 4.7: {@code PATCH /sf/v3/Users({id})}.
   *
   * <p>The reference describes a modified User response. The SDK wraps it in {@link
   * OperationResult}; the reference does not specify an async trigger for this endpoint.
   *
   * <pre>{@code
   * OperationResult<User> updated =
   *     client.users().update("user-1", user, RetryPolicy.retryOnServerError(1));
   * }</pre>
   *
   * @param id user identifier
   * @param user partial or full user payload
   * @param policy retry policy to apply to the request
   * @return operation result wrapping the response; the reference documents a modified user
   */
  public OperationResult<User> update(String id, User user, RetryPolicy policy) {
    return executor.patchOperationResult(executor.entityUri(id), user, User.class, policy);
  }

  /**
   * Deletes a user.
   *
   * <p>API reference section 4.22: {@code DELETE /sf/v3/Users({id})}.
   *
   * <pre>{@code
   * client.users().delete("user-1");
   * }</pre>
   *
   * @param id user identifier
   */
  public void delete(String id) {
    executor.delete(executor.entityUri(id));
  }

  /**
   * Retrieves user preferences.
   *
   * <p>API reference section 4.16: {@code GET /sf/v3/Users({id})/Preferences}.
   *
   * <pre>{@code
   * UserPreferences prefs = client.users().getPreferences("user-1");
   * }</pre>
   *
   * @param id user identifier
   * @return user preferences
   */
  public UserPreferences getPreferences(String id) {
    return executor.get(
        executor.entityActionUri(id, "Preferences"), ODataQuery.empty(), UserPreferences.class);
  }

  /**
   * Updates user preferences.
   *
   * <p>API reference section 4.17: {@code PATCH /sf/v3/Users({id})/Preferences}.
   *
   * <pre>{@code
   * UserPreferences updated = client.users().updatePreferences("user-1", prefs);
   * }</pre>
   *
   * @param id user identifier
   * @param preferences updated preferences payload
   * @return updated user preferences
   */
  public UserPreferences updatePreferences(String id, UserPreferences preferences) {
    return executor.patch(
        executor.entityActionUri(id, "Preferences"), preferences, UserPreferences.class);
  }

  /**
   * Retrieves user security settings.
   *
   * <p>API reference section 4.18: {@code GET /sf/v3/Users({id})/Security}.
   *
   * <pre>{@code
   * UserSecurity security = client.users().getSecurity("user-1");
   * }</pre>
   *
   * @param id user identifier
   * @return user security settings
   */
  public UserSecurity getSecurity(String id) {
    return executor.get(
        executor.entityActionUri(id, "Security"), ODataQuery.empty(), UserSecurity.class);
  }

  /**
   * Updates user security settings.
   *
   * <p>SDK extension: sends {@code PATCH /sf/v3/Users({id})/Security}, as specified in TECH_SPEC
   * section 6.8. API reference section 4.18 documents only GET on this subresource; section 4.7
   * updates Security inside the User payload. This mapping requires verification.
   *
   * <pre>{@code
   * UserSecurity updated = client.users().updateSecurity("user-1", security);
   * }</pre>
   *
   * @param id user identifier
   * @param security updated security payload
   * @return updated user security settings
   */
  public UserSecurity updateSecurity(String id, UserSecurity security) {
    return executor.patch(executor.entityActionUri(id, "Security"), security, UserSecurity.class);
  }

  /**
   * Triggers a password reset for a user.
   *
   * <p>The SDK sends {@code POST /sf/v3/Users({id})/ResetPassword} with no payload. API reference
   * section 4.19 instead uses {@code POST /sf/v3/Users/ResetPassword} with NewPassword and
   * OldPassword in the body. This mapping requires verification.
   *
   * <pre>{@code
   * client.users().resetPassword("user-1");
   * }</pre>
   *
   * @param id user identifier
   */
  public void resetPassword(String id) {
    resetPassword(id, RetryPolicy.DEFAULT);
  }

  /**
   * Triggers a password reset for a user with an explicit retry policy.
   *
   * <p>The SDK sends {@code POST /sf/v3/Users({id})/ResetPassword} with no payload. API reference
   * section 4.19 instead uses {@code POST /sf/v3/Users/ResetPassword} with NewPassword and
   * OldPassword in the body. This mapping requires verification.
   *
   * <pre>{@code
   * client.users().resetPassword("user-1", RetryPolicy.retryOnServerError(1));
   * }</pre>
   *
   * @param id user identifier
   * @param policy retry policy to apply to the request
   */
  public void resetPassword(String id, RetryPolicy policy) {
    executor.post(executor.entityActionUri(id, "ResetPassword"), null, Void.class, policy);
  }

  /**
   * Resends the welcome email for a user.
   *
   * <p>The SDK sends {@code POST /sf/v3/Users({id})/ResendWelcome} with no payload. API reference
   * section 4.21 instead uses {@code POST /sf/v3/Users({id})/WelcomeNotification} with
   * CustomMessage and NotifySender in the body. This mapping requires verification.
   *
   * <pre>{@code
   * client.users().sendWelcomeEmail("user-1");
   * }</pre>
   *
   * @param id user identifier
   */
  public void sendWelcomeEmail(String id) {
    sendWelcomeEmail(id, RetryPolicy.DEFAULT);
  }

  /**
   * Resends the welcome email for a user with an explicit retry policy.
   *
   * <p>The SDK sends {@code POST /sf/v3/Users({id})/ResendWelcome} with no payload. API reference
   * section 4.21 instead uses {@code POST /sf/v3/Users({id})/WelcomeNotification} with
   * CustomMessage and NotifySender in the body. This mapping requires verification.
   *
   * <pre>{@code
   * client.users().sendWelcomeEmail("user-1", RetryPolicy.retryOnServerError(1));
   * }</pre>
   *
   * @param id user identifier
   * @param policy retry policy to apply to the request
   */
  public void sendWelcomeEmail(String id, RetryPolicy policy) {
    executor.post(executor.entityActionUri(id, "ResendWelcome"), null, Void.class, policy);
  }

  /**
   * Lists the groups associated with a user.
   *
   * <p>API reference section 4.40: {@code GET /sf/v3/Users({id})/Groups}.
   *
   * <pre>{@code
   * ODataFeed<Group> groups = client.users().getGroups("user-1");
   * }</pre>
   *
   * @param userId user identifier
   * @return feed of groups for the user
   */
  public ODataFeed<Group> getGroups(String userId) {
    return executor.getCollection(
        executor.entityActionUri(userId, "Groups"), ODataQuery.empty(), GROUP_FEED_TYPE);
  }

  /**
   * Lists all shared folders visible to the current user.
   *
   * <p>API reference section 4.26: {@code GET /sf/v3/Users/AllSharedFolders}.
   *
   * <pre>{@code
   * ODataFeed<Item> folders = client.users().getAllSharedFolders();
   * }</pre>
   *
   * @return feed of all shared folders
   */
  public ODataFeed<Item> getAllSharedFolders() {
    return executor.getCollection(
        executor.entityActionUri("AllSharedFolders"), ODataQuery.empty(), ITEM_FEED_TYPE);
  }
}
