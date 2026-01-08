package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.zkb;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FramePipelineSource.kt */
/* loaded from: classes9.dex */
public final class ob8 {

    /* renamed from: a  reason: collision with root package name */
    public final zkb.b f7966a;
    public final List<fh1> b;

    public ob8(zkb.b bVar, List<fh1> list) {
        Intrinsics.checkNotNullParameter(bVar, "layerSource");
        Intrinsics.checkNotNullParameter(list, "effectUsageList");
        this.f7966a = bVar;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ob8)) {
            return false;
        }
        ob8 ob8 = (ob8) obj;
        if (Intrinsics.areEqual(this.f7966a, ob8.f7966a) && Intrinsics.areEqual(this.b, ob8.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f7966a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FrameTrackLayerSource(layerSource=");
        sb.append(this.f7966a);
        sb.append(", effectUsageList=");
        return irl.a(sb, this.b, ')');
    }
}
