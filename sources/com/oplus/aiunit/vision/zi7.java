package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.workflow.ExportResultStatus;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ExportReply.kt */
/* loaded from: classes8.dex */
public final class zi7 {

    /* renamed from: a  reason: collision with root package name */
    public final ExportResultStatus f13011a;
    public final qyc b;

    public zi7(ExportResultStatus exportResultStatus, qyc qyc) {
        Intrinsics.checkNotNullParameter(exportResultStatus, "status");
        this.f13011a = exportResultStatus;
        this.b = qyc;
    }

    public final boolean equals(Object obj) {
        zi7 zi7;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof zi7) && this.f13011a == (zi7 = (zi7) obj).f13011a && Intrinsics.areEqual(this.b, zi7.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.f13011a.hashCode() * 31;
        qyc qyc = this.b;
        if (qyc == null) {
            i = 0;
        } else {
            i = qyc.hashCode();
        }
        return hashCode + i;
    }

    public final String toString() {
        return "ExportResult(status=" + this.f13011a + ", metadata=" + this.b + ")";
    }
}
