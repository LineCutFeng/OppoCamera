package com.oplus.aiunit.vision;

import com.oplus.aiunit.eraser.data.SegmentData;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SegmentResult.kt */
/* loaded from: classes10.dex */
public final class zqj {

    /* renamed from: a  reason: collision with root package name */
    public final List<yqj> f13104a;
    public final SegmentData b;

    public zqj(List<yqj> list, SegmentData segmentData) {
        Intrinsics.checkNotNullParameter(list, "layers");
        this.f13104a = list;
        this.b = segmentData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zqj)) {
            return false;
        }
        zqj zqj = (zqj) obj;
        if (Intrinsics.areEqual(this.f13104a, zqj.f13104a) && Intrinsics.areEqual(this.b, zqj.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.f13104a.hashCode() * 31;
        SegmentData segmentData = this.b;
        if (segmentData == null) {
            i = 0;
        } else {
            i = segmentData.hashCode();
        }
        return hashCode + i;
    }

    public final String toString() {
        return "SegmentationMetadata(layers=" + this.f13104a + ", labels=" + this.b + ')';
    }
}
