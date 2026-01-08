package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: SharedAlbumExtraInfo.kt */
/* loaded from: classes11.dex */
public final class uck {

    /* renamed from: a  reason: collision with root package name */
    public final String f10756a;

    public uck(String str) {
        Intrinsics.checkNotNullParameter(str, "itemId");
        this.f10756a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof uck) && Intrinsics.areEqual(this.f10756a, ((uck) obj).f10756a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f10756a.hashCode();
    }

    public final String toString() {
        return q15.a(new StringBuilder("SharedAlbumExtraInfo(itemId="), this.f10756a, ')');
    }
}
