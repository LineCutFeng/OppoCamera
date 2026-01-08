package com.oplus.aiunit.breakframe.request;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Keep
/* loaded from: classes6.dex */
public final class BreakFrameCancelList {
    private List<CancelRequest> requestList;

    public BreakFrameCancelList() {
        this(null, 1, null);
    }

    public final List<CancelRequest> getRequestList() {
        return this.requestList;
    }

    public final void setRequestList(List<CancelRequest> list) {
        this.requestList = list;
    }

    public BreakFrameCancelList(List<CancelRequest> list) {
        this.requestList = list;
    }

    public /* synthetic */ BreakFrameCancelList(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list);
    }
}
