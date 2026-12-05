package io.github.indraftsolutions.sharefile.spring.http;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.time.Duration;
import java.util.Objects;
import org.springframework.http.HttpMethod;
import org.springframework.http.client.ClientHttpRequest;
import org.springframework.http.client.ClientHttpRequestFactory;
import org.springframework.http.client.JdkClientHttpRequestFactory;

/**
 * JDK request factory that never follows redirects and applies a per-call read timeout.
 *
 * <p>{@link RestClientHttpTransport} sets the timeout for the current call before executing.
 * Redirects stay disabled so ShareFile bearer tokens are not forwarded to storage-zone hosts.
 */
public final class ShareFileClientHttpRequestFactory implements ClientHttpRequestFactory {

  private final HttpClient httpClient;
  private final ThreadLocal<Duration> requestTimeout = new ThreadLocal<>();

  /**
   * Creates a factory whose HTTP client does not follow redirects.
   *
   * @param connectTimeout connection timeout applied to the shared HTTP client
   */
  public ShareFileClientHttpRequestFactory(Duration connectTimeout) {
    Objects.requireNonNull(connectTimeout, "connectTimeout must not be null");
    this.httpClient =
        HttpClient.newBuilder()
            .followRedirects(HttpClient.Redirect.NEVER)
            .connectTimeout(connectTimeout)
            .build();
  }

  /**
   * Sets the read timeout used by the next request created on this thread.
   *
   * @param timeout per-request timeout, or {@code null} to leave the JDK default
   */
  public void beginRequest(Duration timeout) {
    if (timeout != null) {
      requestTimeout.set(timeout);
    }
  }

  /** Clears the per-request timeout for this thread. */
  public void endRequest() {
    requestTimeout.remove();
  }

  @Override
  public ClientHttpRequest createRequest(URI uri, HttpMethod httpMethod) throws IOException {
    JdkClientHttpRequestFactory delegate = new JdkClientHttpRequestFactory(httpClient);
    Duration timeout = requestTimeout.get();
    if (timeout != null) {
      delegate.setReadTimeout(timeout);
    }
    return delegate.createRequest(uri, httpMethod);
  }
}
