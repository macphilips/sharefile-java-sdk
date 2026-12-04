package io.github.indraftsolutions.sharefile.client;

import io.github.indraftsolutions.sharefile.core.model.response.UploadResult;

/** Callback for observing upload lifecycle events. */
public interface UploadCallback {

  /**
   * Receives the initial upload progress.
   *
   * @param progress current progress snapshot
   */
  default void onStarted(TransferProgress progress) {}

  /**
   * Receives a transfer progress update.
   *
   * @param progress current progress snapshot
   */
  default void onProgress(TransferProgress progress) {}

  /**
   * Receives the completed upload result.
   *
   * @param result completed upload result
   */
  default void onCompleted(UploadResult result) {}

  /**
   * Receives the upload failure.
   *
   * @param error transfer failure
   */
  default void onFailed(Throwable error) {}

  /** Receives notification that the upload was cancelled. */
  default void onCancelled() {}
}
