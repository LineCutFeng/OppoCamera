package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.resource.util.ErrorCode;

/* compiled from: OnLoadFileListener.kt */
/* loaded from: classes11.dex */
public interface oae<T> {
    void onCancel(T t);

    void onError(ErrorCode errorCode, T t);

    void onFinish(T t);

    void onProgress(int i, T t);
}
