package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: VideoSrcInfo.kt */
/* loaded from: classes10.dex */
public final class kin {

    /* renamed from: a  reason: collision with root package name */
    public final String f6342a;

    public kin(String str) {
        Intrinsics.checkNotNullParameter(str, "filePath");
        this.f6342a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof kin) && Intrinsics.areEqual(this.f6342a, ((kin) obj).f6342a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f6342a.hashCode();
    }

    public final String toString() {
        return q15.a(new StringBuilder("VideoSrcInfo(filePath="), this.f6342a, ')');
    }
}
