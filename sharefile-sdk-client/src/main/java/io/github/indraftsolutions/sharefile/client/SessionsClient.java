package io.github.indraftsolutions.sharefile.client;

import io.github.indraftsolutions.sharefile.core.model.Session;
import io.github.indraftsolutions.sharefile.core.odata.ODataQuery;
import java.util.Objects;

/**
 * Explicit ShareFile resource client for `/Sessions` endpoints.
 *
 * <p>These session endpoints are defined by SF-16 and TECH_SPEC. They are not documented in
 * docs/API_REFERENCE.md and require endpoint verification.
 */
public final class SessionsClient {

  private final ResourceRequestExecutor executor;

  SessionsClient(ResourceRequestExecutor executor) {
    this.executor = Objects.requireNonNull(executor, "executor must not be null");
  }

  SessionsClient(ShareFileHttpClient httpClient) {
    this(new ResourceRequestExecutor(httpClient, "/Sessions"));
  }

  /**
   * Retrieves the current session.
   *
   * <pre>{@code
   * Session session = client.sessions().get();
   * }</pre>
   *
   * @return current session
   */
  public Session get() {
    return executor.get(executor.collectionUri(), ODataQuery.empty(), Session.class);
  }

  /**
   * Creates or logs in a session.
   *
   * <pre>{@code
   * Session session = client.sessions().login(sessionPayload);
   * }</pre>
   *
   * @param session session payload
   * @return created session
   */
  public Session login(Session session) {
    return executor.post(executor.collectionUri(), session, Session.class);
  }

  /**
   * Logs out the current session.
   *
   * <pre>{@code
   * client.sessions().logout();
   * }</pre>
   */
  public void logout() {
    executor.delete(executor.collectionUri());
  }
}
