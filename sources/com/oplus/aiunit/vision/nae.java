package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.resource.util.ErrorCode;
import java.util.List;

/* compiled from: OnLoadDataListener.kt */
/* loaded from: classes11.dex */
public interface nae<T> {
    void onError(ErrorCode errorCode);

    void onLoadFinish(List<? extends T> list);

    void onLoadRefresh(List<? extends T> list);
}
