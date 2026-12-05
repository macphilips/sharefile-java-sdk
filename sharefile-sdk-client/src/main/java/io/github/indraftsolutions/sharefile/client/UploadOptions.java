package io.github.indraftsolutions.sharefile.client;

import io.github.indraftsolutions.sharefile.core.model.enums.UploadMethod;
import java.time.Instant;
import lombok.Getter;

/** Upload configuration for the transfer client. */
@Getter
public final class UploadOptions {

  private final UploadMethod method;
  private final int threadCount;
  private final int chunkSizeBytes;
  private final boolean overwrite;
  private final boolean notifyUsers;
  private final boolean autoResume;
  private final int maxResumeAttempts;
  private final Instant clientCreatedDate;
  private final Instant clientModifiedDate;
  private final Integer expirationDays;
  private final TransferProgressListener progressListener;
  private final UploadCallback callback;
  private final String batchId;
  private final boolean batchLast;

  private UploadOptions(Builder builder) {
    this.method = builder.method;
    this.threadCount = builder.threadCount;
    this.chunkSizeBytes = builder.chunkSizeBytes;
    this.overwrite = builder.overwrite;
    this.notifyUsers = builder.notifyUsers;
    this.autoResume = builder.autoResume;
    this.maxResumeAttempts = builder.maxResumeAttempts;
    this.clientCreatedDate = builder.clientCreatedDate;
    this.clientModifiedDate = builder.clientModifiedDate;
    this.expirationDays = builder.expirationDays;
    this.progressListener = builder.progressListener;
    this.callback = builder.callback;
    this.batchId = builder.batchId;
    this.batchLast = builder.batchLast;
  }

  /**
   * Returns options with SDK defaults.
   *
   * @return options with SDK defaults
   */
  public static UploadOptions defaults() {
    return builder().build();
  }

  /**
   * Creates a builder with the default configuration.
   *
   * @return a new builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /** Builder for {@link UploadOptions}. */
  public static final class Builder {
    private UploadMethod method;
    private int threadCount = 4;
    private int chunkSizeBytes = 8 * 1024 * 1024;
    private boolean overwrite;
    private boolean notifyUsers;
    private boolean autoResume = true;
    private int maxResumeAttempts = 3;
    private Instant clientCreatedDate;
    private Instant clientModifiedDate;
    private Integer expirationDays;
    private TransferProgressListener progressListener;
    private UploadCallback callback;
    private String batchId;
    private boolean batchLast;

    private Builder() {}

    /**
     * Sets the method.
     *
     * @param method method
     * @return this builder
     */
    public Builder method(UploadMethod method) {
      this.method = method;
      return this;
    }

    /**
     * Sets the thread count.
     *
     * @param threadCount thread count
     * @return this builder
     */
    public Builder threadCount(int threadCount) {
      this.threadCount = threadCount;
      return this;
    }

    /**
     * Sets the chunk size bytes.
     *
     * @param chunkSizeBytes chunk size bytes
     * @return this builder
     */
    public Builder chunkSizeBytes(int chunkSizeBytes) {
      this.chunkSizeBytes = chunkSizeBytes;
      return this;
    }

    /**
     * Sets the overwrite.
     *
     * @param overwrite overwrite
     * @return this builder
     */
    public Builder overwrite(boolean overwrite) {
      this.overwrite = overwrite;
      return this;
    }

    /**
     * Sets the notify users.
     *
     * @param notifyUsers notify users
     * @return this builder
     */
    public Builder notifyUsers(boolean notifyUsers) {
      this.notifyUsers = notifyUsers;
      return this;
    }

    /**
     * Sets the auto resume.
     *
     * @param autoResume auto resume
     * @return this builder
     */
    public Builder autoResume(boolean autoResume) {
      this.autoResume = autoResume;
      return this;
    }

    /**
     * Sets the max resume attempts.
     *
     * @param maxResumeAttempts max resume attempts
     * @return this builder
     */
    public Builder maxResumeAttempts(int maxResumeAttempts) {
      this.maxResumeAttempts = maxResumeAttempts;
      return this;
    }

    /**
     * Sets the client created date.
     *
     * @param clientCreatedDate client created date
     * @return this builder
     */
    public Builder clientCreatedDate(Instant clientCreatedDate) {
      this.clientCreatedDate = clientCreatedDate;
      return this;
    }

    /**
     * Sets the client modified date.
     *
     * @param clientModifiedDate client modified date
     * @return this builder
     */
    public Builder clientModifiedDate(Instant clientModifiedDate) {
      this.clientModifiedDate = clientModifiedDate;
      return this;
    }

    /**
     * Sets the expiration days.
     *
     * @param expirationDays expiration days
     * @return this builder
     */
    public Builder expirationDays(Integer expirationDays) {
      this.expirationDays = expirationDays;
      return this;
    }

    /**
     * Sets the progress listener.
     *
     * @param progressListener listener for transfer byte counts, or {@code null}
     * @return this builder
     */
    public Builder progressListener(TransferProgressListener progressListener) {
      this.progressListener = progressListener;
      return this;
    }

    /**
     * Sets the callback.
     *
     * @param callback upload lifecycle callback, or {@code null}
     * @return this builder
     */
    public Builder callback(UploadCallback callback) {
      this.callback = callback;
      return this;
    }

    /**
     * Sets the batch id.
     *
     * @param batchId batch id
     * @return this builder
     */
    public Builder batchId(String batchId) {
      this.batchId = batchId;
      return this;
    }

    /**
     * Sets the batch last.
     *
     * @param batchLast batch last
     * @return this builder
     */
    public Builder batchLast(boolean batchLast) {
      this.batchLast = batchLast;
      return this;
    }

    /**
     * Builds the configured UploadOptions.
     *
     * @return the configured instance
     */
    public UploadOptions build() {
      return new UploadOptions(this);
    }
  }
}
