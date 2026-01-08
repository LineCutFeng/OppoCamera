package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: EventBus.kt */
/* loaded from: classes8.dex */
public final class ckb {

    /* renamed from: a  reason: collision with root package name */
    public final String f2828a;

    public ckb(String str) {
        Intrinsics.checkNotNullParameter(str, "language");
        this.f2828a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof ckb) && Intrinsics.areEqual(this.f2828a, ((ckb) obj).f2828a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f2828a.hashCode();
    }

    public final String toString() {
        return q15.a(new StringBuilder("LanguageChangedEvent(language="), this.f2828a, ')');
    }
}
