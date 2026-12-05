package io.github.indraftsolutions.sharefile.client;

import io.github.indraftsolutions.sharefile.core.model.Account;
import io.github.indraftsolutions.sharefile.core.odata.ODataQuery;
import java.util.Objects;

/**
 * Minimal ShareFile resource client for {@code /Accounts}.
 *
 * <p>SF-14 only exposes the current-account lookup needed for {@link
 * ShareFileClient#checkHealth()}. Broader Accounts behavior is deferred to later tickets.
 *
 * <p>API reference section 6 lists further account endpoints that this client does not implement.
 */
public final class AccountsClient {

  private final ResourceRequestExecutor executor;

  AccountsClient(ResourceRequestExecutor executor) {
    this.executor = Objects.requireNonNull(executor, "executor must not be null");
  }

  AccountsClient(ShareFileHttpClient httpClient) {
    this(new ResourceRequestExecutor(httpClient, "/Accounts"));
  }

  /**
   * Retrieves the current ShareFile account.
   *
   * <p>API reference section 6.1: {@code GET /sf/v3/Accounts}.
   *
   * <pre>{@code
   * Account account = client.accounts().get();
   * }</pre>
   *
   * @return current account
   */
  public Account get() {
    return executor.get(executor.collectionUri(), ODataQuery.empty(), Account.class);
  }
}
