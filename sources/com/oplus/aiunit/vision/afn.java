package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: VideoSourceInfo.kt */
/* loaded from: classes9.dex */
public final class afn {

    /* renamed from: a  reason: collision with root package name */
    public final String f1915a;
    public final ok7 b;

    public afn(String str, ok7 ok7) {
        Intrinsics.checkNotNullParameter(str, "filePath");
        Intrinsics.checkNotNullParameter(ok7, "options");
        this.f1915a = str;
        this.b = ok7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof afn)) {
            return false;
        }
        afn afn = (afn) obj;
        if (Intrinsics.areEqual(this.f1915a, afn.f1915a) && Intrinsics.areEqual(this.b, afn.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f1915a.hashCode() * 31);
    }

    public final String toString() {
        return "VideoExportInfo(filePath=" + this.f1915a + ", options=" + this.b + ')';
    }
}
