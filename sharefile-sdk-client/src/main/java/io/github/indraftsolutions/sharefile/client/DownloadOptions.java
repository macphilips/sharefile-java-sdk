package io.github.indraftsolutions.sharefile.client;

/** Download configuration for the transfer client. */
public final class DownloadOptions {

  private final boolean includeAllVersions;
  private final boolean includeDeleted;
  private final TransferProgressListener progressListener;

  private DownloadOptions(Builder builder) {
    this.includeAllVersions = builder.includeAllVersions;
    this.includeDeleted = builder.includeDeleted;
    this.progressListener = builder.progressListener;
  }

  /**
   * Returns options with SDK defaults.
   *
   * @return options with SDK defaults
   */
  public static DownloadOptions defaults() {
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

  /**
   * Returns whether include all versions is enabled.
   *
   * @return the include all versions
   */
  public boolean isIncludeAllVersions() {
    return includeAllVersions;
  }

  /**
   * Returns whether include deleted is enabled.
   *
   * @return the include deleted
   */
  public boolean isIncludeDeleted() {
    return includeDeleted;
  }

  /**
   * Returns the progress listener.
   *
   * @return the progress listener
   */
  public TransferProgressListener getProgressListener() {
    return progressListener;
  }

  /** Builder for {@link DownloadOptions}. */
  public static final class Builder {
    private boolean includeAllVersions;
    private boolean includeDeleted;
    private TransferProgressListener progressListener;

    private Builder() {}

    /**
     * Sets the include all versions.
     *
     * @param includeAllVersions include all versions
     * @return this builder
     */
    public Builder includeAllVersions(boolean includeAllVersions) {
      this.includeAllVersions = includeAllVersions;
      return this;
    }

    /**
     * Sets the include deleted.
     *
     * @param includeDeleted include deleted
     * @return this builder
     */
    public Builder includeDeleted(boolean includeDeleted) {
      this.includeDeleted = includeDeleted;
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
     * Builds the configured DownloadOptions.
     *
     * @return the configured instance
     */
    public DownloadOptions build() {
      return new DownloadOptions(this);
    }
  }
}
