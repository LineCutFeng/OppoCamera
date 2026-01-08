package com.oplus.aiunit.eraser.data;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SegmentTags {

    /* renamed from: a  reason: collision with root package name */
    public List<String> f1679a;
    public List<String> b;

    public SegmentTags() {
        this(null, null, 3, null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.aiunit.eraser.data.SegmentTags */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SegmentTags copy$default(SegmentTags segmentTags, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = segmentTags.f1679a;
        }
        if ((i & 2) != 0) {
            list2 = segmentTags.b;
        }
        return segmentTags.copy(list, list2);
    }

    public final List<String> component1() {
        return this.f1679a;
    }

    public final List<String> component2() {
        return this.b;
    }

    public final SegmentTags copy(List<String> list, List<String> list2) {
        return new SegmentTags(list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SegmentTags)) {
            return false;
        }
        SegmentTags segmentTags = (SegmentTags) obj;
        if (Intrinsics.areEqual(this.f1679a, segmentTags.f1679a) && Intrinsics.areEqual(this.b, segmentTags.b)) {
            return true;
        }
        return false;
    }

    public final List<String> getCn() {
        return this.b;
    }

    public final List<String> getEn() {
        return this.f1679a;
    }

    public int hashCode() {
        int i;
        List<String> list = this.f1679a;
        int i2 = 0;
        if (list == null) {
            i = 0;
        } else {
            i = list.hashCode();
        }
        int i3 = i * 31;
        List<String> list2 = this.b;
        if (list2 != null) {
            i2 = list2.hashCode();
        }
        return i3 + i2;
    }

    public final void setCn(List<String> list) {
        this.b = list;
    }

    public final void setEn(List<String> list) {
        this.f1679a = list;
    }

    public String toString() {
        List<String> list = this.f1679a;
        List<String> list2 = this.b;
        return "SegmentTags(en=" + list + ", cn=" + list2 + ")";
    }

    public SegmentTags(List<String> list, List<String> list2) {
        this.f1679a = list;
        this.b = list2;
    }

    public /* synthetic */ SegmentTags(List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : list2);
    }
}
