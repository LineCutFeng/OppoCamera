package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.operating.ResultCode;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OperatingExtendDataChecker.kt */
/* loaded from: classes10.dex */
public final class oa3 {

    /* renamed from: a  reason: collision with root package name */
    public final ResultCode f7956a;
    public final List<yde> b;

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.yde> */
    /* JADX WARN: Multi-variable type inference failed */
    public oa3(ResultCode resultCode, List<? extends yde> list) {
        Intrinsics.checkNotNullParameter(resultCode, "code");
        Intrinsics.checkNotNullParameter(list, "records");
        this.f7956a = resultCode;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        oa3 oa3;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof oa3) && this.f7956a == (oa3 = (oa3) obj).f7956a && Intrinsics.areEqual(this.b, oa3.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f7956a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CheckResult(code=");
        sb.append(this.f7956a);
        sb.append(", records=");
        return irl.a(sb, this.b, ')');
    }
}
