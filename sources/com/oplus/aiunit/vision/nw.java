package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.aiask.data.Reference;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AiAskClickResultData.kt */
/* loaded from: classes8.dex */
public final class nw {

    /* renamed from: a  reason: collision with root package name */
    public final Reference f7796a;
    public final boolean b;

    public nw(Reference reference, boolean z) {
        Intrinsics.checkNotNullParameter(reference, "reference");
        this.f7796a = reference;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nw)) {
            return false;
        }
        nw nwVar = (nw) obj;
        if (Intrinsics.areEqual(this.f7796a, nwVar.f7796a) && this.b == nwVar.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.f7796a.hashCode() * 31);
    }

    public final String toString() {
        return "AiAskClickResultData(reference=" + this.f7796a + ", isMore=" + this.b + ")";
    }
}
