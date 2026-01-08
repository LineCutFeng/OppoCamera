package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FramePipelineSource.kt */
/* loaded from: classes9.dex */
public final class pb8 {

    /* renamed from: a  reason: collision with root package name */
    public final vi1 f8415a;
    public final List<ob8> b;

    public pb8(vi1 vi1, ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "layerSourceList");
        this.f8415a = vi1;
        this.b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pb8)) {
            return false;
        }
        pb8 pb8 = (pb8) obj;
        if (Intrinsics.areEqual(this.f8415a, pb8.f8415a) && Intrinsics.areEqual(this.b, pb8.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        vi1 vi1 = this.f8415a;
        if (vi1 == null) {
            return this.b.hashCode() + 0;
        }
        vi1.getClass();
        throw null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FrameTrackSource(transition=");
        sb.append(this.f8415a);
        sb.append(", layerSourceList=");
        return irl.a(sb, this.b, ')');
    }
}
