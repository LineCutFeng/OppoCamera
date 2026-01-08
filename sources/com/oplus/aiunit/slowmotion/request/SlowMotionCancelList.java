package com.oplus.aiunit.slowmotion.request;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Keep
/* loaded from: classes7.dex */
public final class SlowMotionCancelList {
    private List<CancelRequest> requestList;

    public SlowMotionCancelList() {
        this(null, 1, null);
    }

    public final List<CancelRequest> getRequestList() {
        return this.requestList;
    }

    public final void setRequestList(List<CancelRequest> list) {
        this.requestList = list;
    }

    public SlowMotionCancelList(List<CancelRequest> list) {
        this.requestList = list;
    }

    public /* synthetic */ SlowMotionCancelList(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list);
    }
}
