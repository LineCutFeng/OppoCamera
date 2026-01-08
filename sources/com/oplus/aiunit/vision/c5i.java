package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.download.ProcessResultCode;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Processor.kt */
/* loaded from: classes9.dex */
public final class c5i {

    /* renamed from: a  reason: collision with root package name */
    public final ProcessResultCode f2652a;
    public final boolean b;

    public c5i(ProcessResultCode processResultCode) {
        boolean z;
        Intrinsics.checkNotNullParameter(processResultCode, "code");
        this.f2652a = processResultCode;
        if (processResultCode == ProcessResultCode.SUCCESS) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof c5i) && this.f2652a == ((c5i) obj).f2652a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f2652a.hashCode();
    }

    public final String toString() {
        return "ProcessResult[code=" + this.f2652a + ']';
    }
}
