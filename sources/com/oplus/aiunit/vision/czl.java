package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.codec.language.Soundex;

/* compiled from: PreviewVM.kt */
/* loaded from: classes10.dex */
public final class czl {

    /* renamed from: a  reason: collision with root package name */
    public final ioa f3063a;
    public final ioa b;

    public czl(ioa ioa, ioa ioa2) {
        Intrinsics.checkNotNullParameter(ioa2, "current");
        this.f3063a = ioa;
        this.b = ioa2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof czl)) {
            return false;
        }
        czl czl = (czl) obj;
        if (Intrinsics.areEqual(this.f3063a, czl.f3063a) && Intrinsics.areEqual(this.b, czl.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        ioa ioa = this.f3063a;
        if (ioa == null) {
            i = 0;
        } else {
            i = ioa.hashCode();
        }
        return this.b.hashCode() + (i * 31);
    }

    public final String toString() {
        Integer num;
        StringBuilder sb = new StringBuilder("TextureDiff(previous(");
        Integer num2 = null;
        ioa ioa = this.f3063a;
        if (ioa != null) {
            num = Integer.valueOf(ioa.getWidth());
        } else {
            num = null;
        }
        sb.append(num);
        sb.append(Soundex.SILENT_MARKER);
        if (ioa != null) {
            num2 = Integer.valueOf(ioa.getHeight());
        }
        sb.append(num2);
        sb.append("), current(");
        ioa ioa2 = this.b;
        sb.append(ioa2.getWidth());
        sb.append(Soundex.SILENT_MARKER);
        sb.append(ioa2.getHeight());
        sb.append(')');
        return sb.toString();
    }
}
