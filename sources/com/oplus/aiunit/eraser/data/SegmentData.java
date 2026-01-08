package com.oplus.aiunit.eraser.data;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SegmentData {

    /* renamed from: a  reason: collision with root package name */
    public List<Integer> f1678a;
    public SegmentTags b;
    public String c;

    public SegmentData() {
        this(null, null, 3, null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.aiunit.eraser.data.SegmentData */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SegmentData copy$default(SegmentData segmentData, List list, SegmentTags segmentTags, int i, Object obj) {
        if ((i & 1) != 0) {
            list = segmentData.f1678a;
        }
        if ((i & 2) != 0) {
            segmentTags = segmentData.b;
        }
        return segmentData.copy(list, segmentTags);
    }

    public final List<Integer> component1() {
        return this.f1678a;
    }

    public final SegmentTags component2() {
        return this.b;
    }

    public final SegmentData copy(List<Integer> list, SegmentTags segmentTags) {
        return new SegmentData(list, segmentTags);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SegmentData)) {
            return false;
        }
        SegmentData segmentData = (SegmentData) obj;
        if (Intrinsics.areEqual(this.f1678a, segmentData.f1678a) && Intrinsics.areEqual(this.b, segmentData.b)) {
            return true;
        }
        return false;
    }

    public final List<Integer> getIds() {
        return this.f1678a;
    }

    public final String getJsonStr() {
        return this.c;
    }

    public final SegmentTags getTags() {
        return this.b;
    }

    public int hashCode() {
        int i;
        List<Integer> list = this.f1678a;
        int i2 = 0;
        if (list == null) {
            i = 0;
        } else {
            i = list.hashCode();
        }
        int i3 = i * 31;
        SegmentTags segmentTags = this.b;
        if (segmentTags != null) {
            i2 = segmentTags.hashCode();
        }
        return i3 + i2;
    }

    public final void setIds(List<Integer> list) {
        this.f1678a = list;
    }

    public final void setJsonStr(String str) {
        this.c = str;
    }

    public final void setTags(SegmentTags segmentTags) {
        this.b = segmentTags;
    }

    public final String toJson() {
        return this.c;
    }

    public String toString() {
        List<Integer> list = this.f1678a;
        SegmentTags segmentTags = this.b;
        return "SegmentData(ids=" + list + ", tags=" + segmentTags + ")";
    }

    public SegmentData(List<Integer> list, SegmentTags segmentTags) {
        this.f1678a = list;
        this.b = segmentTags;
    }

    public /* synthetic */ SegmentData(List list, SegmentTags segmentTags, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : segmentTags);
    }
}
