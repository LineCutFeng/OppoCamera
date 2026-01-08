package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: PostCard.kt */
/* loaded from: classes10.dex */
public final class pkh {

    /* renamed from: a  reason: collision with root package name */
    public final String f8540a;

    public pkh(String str) {
        Intrinsics.checkNotNullParameter(str, "routerName");
        this.f8540a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof pkh) && Intrinsics.areEqual(this.f8540a, ((pkh) obj).f8540a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f8540a.hashCode();
    }

    public final String toString() {
        return q15.a(new StringBuilder("PostCard(routerName="), this.f8540a, ')');
    }
}
