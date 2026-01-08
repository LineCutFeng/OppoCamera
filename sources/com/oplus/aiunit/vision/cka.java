package com.oplus.aiunit.vision;

import com.oplus.aiwidgets.sdk.data.AIWidgetInfo;
import com.oplus.aiwidgets.sdk.data.AIWidgetMessage;
import com.oplus.aiwidgets.sdk.data.AIWidgetResponse;
import java.util.List;

/* compiled from: IResolverCallback.kt */
/* loaded from: classes7.dex */
public interface cka {
    void onAbort(long j, AIWidgetMessage aIWidgetMessage);

    void onComplete(long j, AIWidgetMessage aIWidgetMessage);

    void onError(int i);

    void onRefresh();

    void onResponse(long j, List<AIWidgetInfo> list, List<AIWidgetResponse> list2);
}
