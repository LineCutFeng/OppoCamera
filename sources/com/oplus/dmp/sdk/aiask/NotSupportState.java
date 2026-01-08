package com.oplus.dmp.sdk.aiask;

import kotlin.Metadata;

/* compiled from: AIAskState.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\u0002HÖ\u0001J\t\u0010\t\u001a\u00020\nHÖ\u0001¨\u0006\u000b"}, d2 = {"Lcom/oplus/dmp/sdk/aiask/NotSupportState;", "Lcom/oplus/dmp/sdk/aiask/AIAskState;", "", "()V", "equals", "", "other", "", "hashCode", "toString", "", "aiask_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class NotSupportState extends AIAskState<Integer, NotSupportState> {
    public static final NotSupportState INSTANCE = new NotSupportState();

    private NotSupportState() {
        super(-9, null, 2, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NotSupportState)) {
            return false;
        }
        NotSupportState notSupportState = (NotSupportState) obj;
        return true;
    }

    public int hashCode() {
        return -965622197;
    }

    public String toString() {
        return "NotSupportState";
    }
}
