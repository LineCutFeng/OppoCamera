package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FramePipelineSource.kt */
/* loaded from: classes9.dex */
public final class nb8 {

    /* renamed from: a  reason: collision with root package name */
    public final long f7520a;
    public final IAvSink b;
    public final List<pb8> c;
    public final int d;

    public nb8(long j, IAvSink iAvSink, ArrayList arrayList, int i) {
        Intrinsics.checkNotNullParameter(iAvSink, "sink");
        Intrinsics.checkNotNullParameter(arrayList, "trackSourceList");
        this.f7520a = j;
        this.b = iAvSink;
        this.c = arrayList;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nb8)) {
            return false;
        }
        nb8 nb8 = (nb8) obj;
        if (this.f7520a == nb8.f7520a && Intrinsics.areEqual(this.b, nb8.b) && Intrinsics.areEqual(this.c, nb8.c) && this.d == nb8.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        return Integer.hashCode(this.d) + ra3.a(this.c, (hashCode + (Long.hashCode(this.f7520a) * 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FrameSource(streamTime=");
        sb.append(this.f7520a);
        sb.append(", sink=");
        sb.append(this.b);
        sb.append(", trackSourceList=");
        sb.append(this.c);
        sb.append(", requestCode=");
        return kj1.a(sb, this.d, ')');
    }
}
