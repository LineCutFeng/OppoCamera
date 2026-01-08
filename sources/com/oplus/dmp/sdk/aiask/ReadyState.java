package com.oplus.dmp.sdk.aiask;

import kotlin.Metadata;

/* compiled from: AIAskState.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/oplus/dmp/sdk/aiask/ReadyState;", "Lcom/oplus/dmp/sdk/aiask/AIAskState;", "", "Lcom/oplus/dmp/sdk/aiask/NotSupportState;", "()V", "equals", "", "other", "", "hashCode", "toString", "", "aiask_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ReadyState extends AIAskState<Integer, NotSupportState> {
    public static final ReadyState INSTANCE = new ReadyState();

    private ReadyState() {
        super(Integer.MIN_VALUE, null, 2, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReadyState)) {
            return false;
        }
        ReadyState readyState = (ReadyState) obj;
        return true;
    }

    public int hashCode() {
        return 2123509016;
    }

    public String toString() {
        return "ReadyState";
    }
}
