package com.oplus.aisubsystem.sdk.api.callback;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&¨\u0006\b"}, d2 = {"Lcom/oplus/aisubsystem/sdk/api/callback/DownloadCallback;", "", "onDownloadCompleted", "", "onDownloadFailed", "onDownloadPending", "onDownloadProgress", "onDownloadStarted", "aiunit.sdk.aisubsystem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface DownloadCallback {
    void onDownloadCompleted();

    void onDownloadFailed();

    void onDownloadPending();

    void onDownloadProgress();

    void onDownloadStarted();
}
