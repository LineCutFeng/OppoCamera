package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.foundation.util.collections.ConcurrentExtraMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.LongRange;

/* compiled from: TimeNode.kt */
/* loaded from: classes8.dex */
public final class gam {

    /* renamed from: a  reason: collision with root package name */
    public final String f4497a;
    public final int b;
    public final long c;
    public final LongRange d;
    public final IntRange e;
    public IntRange f;
    public List<String> g;
    public eq4 h;
    public final String i;
    public int j;
    public int k;
    public int l;
    public int m = -1;
    public final ConcurrentExtraMap n = new ConcurrentExtraMap();

    public gam(String str, int i, long j, LongRange longRange, IntRange intRange, IntRange intRange2, List<String> list, eq4 eq4, String str2) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(longRange, "timeRange");
        Intrinsics.checkNotNullParameter(intRange, "itemRange");
        Intrinsics.checkNotNullParameter(intRange2, "blockRange");
        this.f4497a = str;
        this.b = i;
        this.c = j;
        this.d = longRange;
        this.e = intRange;
        this.f = intRange2;
        this.g = list;
        this.h = eq4;
        this.i = str2;
        this.j = CollectionsKt.count(intRange);
        this.k = CollectionsKt.count(intRange);
        this.l = intRange.getFirst();
    }

    public final boolean a() {
        if (this.k - CollectionsKt.count(this.e) > 0) {
            return true;
        }
        return false;
    }

    public final boolean b() {
        LongRange longRange = this.d;
        return !uam.y(Long.valueOf(longRange.getFirst()), Long.valueOf(longRange.getLast()));
    }

    public final void c(boolean z, boolean z2) {
        ConcurrentExtraMap concurrentExtraMap = this.n;
        concurrentExtraMap.remove((Object) "timeTitle");
        concurrentExtraMap.remove((Object) "title");
        concurrentExtraMap.remove((Object) "subTitle");
        concurrentExtraMap.putBoolean("locationTitleDirty", z2);
        if (z) {
            concurrentExtraMap.remove((Object) "locationTitle");
        }
    }

    public final void d(int i) {
        boolean z;
        IntRange intRange = this.e;
        int first = intRange.getFirst();
        if (i > intRange.getLast() || first > i) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            kg8.o("TIMELINE.TimeNode", "updateCoverIndex. error. value[" + i + "] out of itemRange[" + intRange + "].", null);
            return;
        }
        this.l = i;
    }

    public final String toString() {
        int i;
        StringBuilder sb = new StringBuilder("(");
        LongRange longRange = this.d;
        sb.append(longRange.getFirst());
        sb.append(FileHighlighter.PARAMS_DIVIDER);
        sb.append(longRange.getLast());
        sb.append(')');
        String sb2 = sb.toString();
        long j = this.c;
        String valueOf = String.valueOf(j);
        if (bi8.f2380a) {
            valueOf = uam.e(j);
            Intrinsics.checkNotNullExpressionValue(valueOf, "getDateString(...)");
            sb2 = "(" + uam.e(longRange.getFirst()) + FileHighlighter.PARAMS_DIVIDER + uam.e(longRange.getLast()) + ')';
        }
        StringBuilder sb3 = new StringBuilder("index: ");
        y8b.a(sb3, this.b, ", date: ", valueOf, ", node: ");
        sb3.append(sb2);
        sb3.append(", pos(");
        IntRange intRange = this.e;
        sb3.append(intRange.getFirst());
        sb3.append(FileHighlighter.PARAMS_DIVIDER);
        sb3.append(intRange.getLast());
        sb3.append("), block(");
        sb3.append(this.f.getFirst());
        sb3.append(FileHighlighter.PARAMS_DIVIDER);
        sb3.append(this.f.getLast());
        sb3.append("), count: ");
        sb3.append(w65.k(intRange));
        sb3.append(", id: ");
        sb3.append(this.f4497a);
        sb3.append(", location: ");
        List<String> list = this.g;
        if (list != null) {
            i = list.size();
        } else {
            i = 0;
        }
        sb3.append(i);
        sb3.append(", itemCount:");
        sb3.append(this.j);
        sb3.append(", totalCount=");
        sb3.append(this.k);
        sb3.append(", isPicMerge:");
        sb3.append(b());
        return sb3.toString();
    }
}
