package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: ISaveAble.kt */
/* loaded from: classes8.dex */
public final class ncj extends mcj {

    /* renamed from: a  reason: collision with root package name */
    public final String f7542a;

    public ncj() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof ncj) && Intrinsics.areEqual(this.f7542a, ((ncj) obj).f7542a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f7542a.hashCode();
    }

    public final String toString() {
        return q15.a(new StringBuilder("SaveStateIdle(empty="), this.f7542a, ')');
    }

    public ncj(int i) {
        Intrinsics.checkNotNullParameter("", "empty");
        this.f7542a = "";
    }
}
