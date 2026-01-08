package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.systemdependencies.export.ExportErrorCode;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ExportManager.kt */
/* loaded from: classes8.dex */
public final class v77 {

    /* renamed from: a  reason: collision with root package name */
    public final ExportErrorCode f11124a;
    public final ot4 b;

    public v77(ExportErrorCode exportErrorCode, ot4 ot4) {
        Intrinsics.checkNotNullParameter(exportErrorCode, "errorCode");
        Intrinsics.checkNotNullParameter(ot4, "contentSize");
        this.f11124a = exportErrorCode;
        this.b = ot4;
    }

    public final boolean equals(Object obj) {
        v77 v77;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof v77) && this.f11124a == (v77 = (v77) obj).f11124a && Intrinsics.areEqual(this.b, v77.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f11124a.hashCode() * 31);
    }

    public final String toString() {
        return "EncoderVideoResult(errorCode=" + this.f11124a + ", contentSize=" + this.b + ")";
    }

    public /* synthetic */ v77(ExportErrorCode exportErrorCode) {
        this(exportErrorCode, new ot4(0, 0, 0));
    }
}
