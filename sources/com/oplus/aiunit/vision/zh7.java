package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.systemdependencies.export.ExportErrorCode;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ExportWorker.kt */
/* loaded from: classes8.dex */
public final class zh7 {

    /* renamed from: a  reason: collision with root package name */
    public final ExportErrorCode f13001a;

    public zh7(ExportErrorCode exportErrorCode) {
        Intrinsics.checkNotNullParameter(exportErrorCode, "code");
        this.f13001a = exportErrorCode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof zh7) && this.f13001a == ((zh7) obj).f13001a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f13001a.hashCode();
    }

    public final String toString() {
        return "ExportError(code=" + this.f13001a + ")";
    }
}
