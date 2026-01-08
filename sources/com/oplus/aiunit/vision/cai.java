package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.aiask.AIAskManager;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: QueryEntry.kt */
/* loaded from: classes7.dex */
public final class cai {

    /* renamed from: a  reason: collision with root package name */
    public final String f2697a;
    public final int b;

    public cai(String str, int i) {
        Intrinsics.checkNotNullParameter(str, AIAskManager.KEY_QUERY);
        this.f2697a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cai)) {
            return false;
        }
        cai cai = (cai) obj;
        if (Intrinsics.areEqual(this.f2697a, cai.f2697a) && this.b == cai.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.f2697a.hashCode() * 31);
    }

    public final String toString() {
        return "QueryEntry(query=" + this.f2697a + ", queryType=" + this.b + ")";
    }
}
