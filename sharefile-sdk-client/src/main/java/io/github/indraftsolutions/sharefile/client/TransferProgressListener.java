package io.github.indraftsolutions.sharefile.client;

/** Callback for observing transfer progress updates. */
@FunctionalInterface
public interface TransferProgressListener {

  /**
   * Receives a transfer progress update.
   *
   * @param bytesTransferred number of bytes transferred
   * @param totalBytes total transfer size in bytes
   */
  void onProgress(long bytesTransferred, long totalBytes);
}
