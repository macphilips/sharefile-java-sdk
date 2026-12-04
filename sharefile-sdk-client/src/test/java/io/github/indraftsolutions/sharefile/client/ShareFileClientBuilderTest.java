package io.github.indraftsolutions.sharefile.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.github.indraftsolutions.sharefile.client.auth.InMemoryTokenStore;
import io.github.indraftsolutions.sharefile.client.spi.CredentialProvider;
import io.github.indraftsolutions.sharefile.client.spi.Credentials;
import io.github.indraftsolutions.sharefile.core.model.OAuthToken;
import java.time.Instant;
import java.util.concurrent.atomic.AtomicInteger;
import org.junit.jupiter.api.Test;

class ShareFileClientBuilderTest {

  @Test
  void authorizationCodeBuilderBuildsSuccessfully() {
    try (ShareFileClient client =
        ShareFileClient.builder()
            .subdomain("testco")
            .clientCredentials("client-id", "client-secret")
            .authorizationCode("auth-code")
            .httpTransport(new ClientTestSupport.TestTransport())
            .build()) {
      assertNotNull(client);
      assertNotNull(client.items());
    }
  }

  @Test
  void authorizationCodeRedirectUriBuilderBuildsSuccessfully() {
    try (ShareFileClient client =
        ShareFileClient.builder()
            .subdomain("testco")
            .clientCredentials("client-id", "client-secret")
            .authorizationCodeRedirectUri("https://example.com/callback?code=auth-code&h=signature")
            .httpTransport(new ClientTestSupport.TestTransport())
            .build()) {
      assertNotNull(client);
      assertNotNull(client.items());
    }
  }

  @Test
  void credentialProviderIsResolvedOnceAtBuild() {
    AtomicInteger calls = new AtomicInteger();
    CredentialProvider provider =
        () -> {
          calls.incrementAndGet();
          return Credentials.builder()
              .clientCredentials("client-id", "client-secret")
              .passwordGrant("user@example.com", "pass123")
              .build();
        };

    try (ShareFileClient client =
        ShareFileClient.builder()
            .subdomain("testco")
            .credentialProvider(provider)
            .httpTransport(new ClientTestSupport.TestTransport())
            .build()) {
      assertNotNull(client);
      assertEquals(1, calls.get());
    }
  }

  @Test
  void expiredStoredTokenRefreshesWithoutCallingCredentialProviderAgain() {
    AtomicInteger calls = new AtomicInteger();
    CredentialProvider provider =
        () -> {
          calls.incrementAndGet();
          return Credentials.builder()
              .clientCredentials("client-id", "client-secret")
              .passwordGrant("user@example.com", "pass123")
              .build();
        };
    InMemoryTokenStore tokenStore = new InMemoryTokenStore();
    OAuthToken expired = new OAuthToken();
    expired.setAccessToken("expired-access");
    expired.setRefreshToken("refresh-1");
    expired.setExpiresAt(Instant.now().minusSeconds(30));
    tokenStore.save(expired);

    ClientTestSupport.TestTransport transport = new ClientTestSupport.TestTransport();
    transport.enqueueJsonResponse(
        200,
        """
        {"access_token":"new-access","refresh_token":"new-refresh","expires_in":3600}
        """);
    transport.enqueueJsonResponse(
        200,
        """
        {"Subdomain":"testco"}
        """);

    try (ShareFileClient client =
        ShareFileClient.builder()
            .subdomain("testco")
            .credentialProvider(provider)
            .tokenStore(tokenStore)
            .httpTransport(transport)
            .build()) {
      assertEquals(1, calls.get());
      assertEquals("testco", client.accounts().get().getSubdomain());
      assertEquals(1, calls.get());
      String refreshBody = transport.requests.get(0).body();
      assertTrue(refreshBody.contains("grant_type=refresh_token"));
      assertTrue(refreshBody.contains("client_id=client-id"));
      assertTrue(refreshBody.contains("client_secret=client-secret"));
      assertFalse(refreshBody.contains("username="));
    }
  }

  @Test
  void buildRejectsMissingSubdomain() {
    IllegalStateException ex =
        assertThrows(
            IllegalStateException.class,
            () ->
                ShareFileClient.builder()
                    .clientCredentials("client-id", "client-secret")
                    .authorizationCode("auth-code")
                    .build());

    assertEquals("subdomain must be configured", ex.getMessage());
  }

  @Test
  void buildRejectsMissingAuthConfiguration() {
    IllegalStateException ex =
        assertThrows(
            IllegalStateException.class,
            () -> ShareFileClient.builder().subdomain("testco").build());

    assertEquals("One authentication approach must be configured", ex.getMessage());
  }

  @Test
  void buildRejectsInvalidAuthCombinations() {
    assertThrows(
        IllegalStateException.class,
        () ->
            ShareFileClient.builder()
                .subdomain("testco")
                .clientCredentials("client-id", "client-secret")
                .build());

    assertThrows(
        IllegalStateException.class,
        () ->
            ShareFileClient.builder()
                .subdomain("testco")
                .authorizationCode("code")
                .passwordGrant("user", "pass")
                .clientCredentials("client-id", "client-secret")
                .build());

    assertThrows(
        IllegalStateException.class,
        () ->
            ShareFileClient.builder().subdomain("testco").accessToken("seeded", "refresh").build());

    assertThrows(
        IllegalStateException.class,
        () ->
            ShareFileClient.builder()
                .subdomain("testco")
                .credentialProvider(
                    () ->
                        Credentials.builder()
                            .clientCredentials("client-id", "client-secret")
                            .passwordGrant("user", "pass")
                            .build())
                .authorizationCode("code")
                .clientCredentials("client-id", "client-secret")
                .build());
  }

  @Test
  void baseUrlOverrideRoutesApiCallsToOverride() {
    ClientTestSupport.TestTransport transport = new ClientTestSupport.TestTransport();
    transport.enqueueJsonResponse(200, "{\"Id\":\"home\",\"Name\":\"Home\"}");

    try (ShareFileClient client =
        ShareFileClient.builder()
            .subdomain("testco")
            .clientCredentials("client-id", "client-secret")
            .accessToken("seeded-token", "seeded-refresh")
            .httpTransport(transport)
            .baseUrl("https://wiremock.local/sf/v3")
            .build()) {
      client.items().getById("home");
    }

    assertEquals(
        "https://wiremock.local/sf/v3/Items(home)", transport.getLastRequest().uri().toString());
  }
}
