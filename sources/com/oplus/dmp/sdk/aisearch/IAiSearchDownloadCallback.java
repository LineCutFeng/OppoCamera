package com.oplus.dmp.sdk.aisearch;

/* loaded from: classes5.dex */
public interface IAiSearchDownloadCallback {
    void onEnd(int i, String str);

    void onFinished();

    void onProgress(ParamPackage paramPackage);

    void onSetup();

    void onStart();
}
