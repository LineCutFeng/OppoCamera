package com.oplus.aiunit.slowmotion.request;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Keep
/* loaded from: classes7.dex */
public final class SlowMotionRequestList {
    private List<SlowMotionRequest> requestList;

    public SlowMotionRequestList() {
        this(null, 1, null);
    }

    public final List<SlowMotionRequest> getRequestList() {
        return this.requestList;
    }

    public final void setRequestList(List<SlowMotionRequest> list) {
        this.requestList = list;
    }

    public SlowMotionRequestList(List<SlowMotionRequest> list) {
        this.requestList = list;
    }

    public /* synthetic */ SlowMotionRequestList(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list);
    }
}
