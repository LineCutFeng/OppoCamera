package com.oplus.gallery.business_lib.timeline.diff;

import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.oplus.aiunit.vision.c72;
import com.oplus.aiunit.vision.e72;
import com.oplus.aiunit.vision.okh;
import com.oplus.aiunit.vision.x62;
import com.oplus.aiunit.vision.ybm;
import com.oplus.aiunit.vision.z8o;
import com.oplus.gallery.business_lib.timeline.diff.c;
import com.oplus.gallery.business_lib.timeline.view.TimelineView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* compiled from: BlockAdapter.kt */
@SourceDebugExtension({"SMAP\nBlockAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BlockAdapter.kt\ncom/oplus/gallery/business_lib/timeline/diff/BlockAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,108:1\n1#2:109\n*E\n"})
/* loaded from: classes8.dex */
public final class a extends ElementAdapter<c72> {
    public final e72 o;
    public final Function0<ybm> p;
    public final String q;
    public final int r;
    public final int s;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(TimelineView timelineView, boolean z, e72 e72, z8o z8o) {
        super(timelineView, z);
        Intrinsics.checkNotNullParameter(timelineView, "targetView");
        Intrinsics.checkNotNullParameter(e72, "layouter");
        Intrinsics.checkNotNullParameter(z8o, "timelineInfoGetter");
        this.o = e72;
        this.p = z8o;
        this.q = "TIMELINE.BlockAdapter." + e72.d;
        int i = e72.d.d * 1;
        this.r = i;
        this.s = i;
    }

    public final IntRange C(IntRange intRange) {
        Intrinsics.checkNotNullParameter(intRange, "range");
        if (intRange.isEmpty()) {
            return IntRange.Companion.getEMPTY();
        }
        return new IntRange(RangesKt.coerceAtLeast(intRange.getFirst() - 2, 0), RangesKt.coerceAtMost(intRange.getLast() + 2, this.o.Z() - 1));
    }

    @Override // com.oplus.gallery.business_lib.timeline.diff.c.a
    public final void b(ElementHolder elementHolder, float f) {
        c72 c72 = (c72) elementHolder;
        Intrinsics.checkNotNullParameter(c72, "holder");
        c72.b = f;
        float f2 = (f * 0.3f) + 0.7f;
        c72.e = f2;
        c72.f = f2;
    }

    @Override // com.oplus.gallery.business_lib.timeline.diff.c.a
    public final void i(ElementHolder elementHolder, float f) {
        c72 c72 = (c72) elementHolder;
        Intrinsics.checkNotNullParameter(c72, "holder");
        c72.b = 1.0f - f;
        float f2 = 1.0f - (f * 0.3f);
        c72.e = f2;
        c72.f = f2;
    }

    @Override // com.oplus.gallery.business_lib.timeline.diff.c.a
    public final void j(ElementHolder elementHolder, float f) {
        c72 c72 = (c72) elementHolder;
        Intrinsics.checkNotNullParameter(c72, "holder");
        COUIMoveEaseInterpolator cOUIMoveEaseInterpolator = c.l;
        c.b.a(c72.h.b, c72.i.b, f, c72.f13625a);
    }

    @Override // com.oplus.gallery.business_lib.timeline.diff.ElementAdapter
    public final String m() {
        return this.q;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.gallery.business_lib.timeline.diff.ElementHolder] */
    @Override // com.oplus.gallery.business_lib.timeline.diff.ElementAdapter
    public final boolean p(c72 c72) {
        c72 c722 = c72;
        Intrinsics.checkNotNullParameter(c722, "holder");
        int i = this.o.A;
        IntRange intRange = new IntRange(i, this.f13624a.getHeight() + i);
        if (ElementAdapter.o(c722.f13625a, intRange) || ElementAdapter.o(c722.h.b, intRange) || ElementAdapter.o(c722.i.b, intRange)) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.gallery.business_lib.timeline.diff.ElementAdapter
    public final int q() {
        return this.o.Z();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.gallery.business_lib.timeline.diff.ElementHolder, int, boolean] */
    @Override // com.oplus.gallery.business_lib.timeline.diff.ElementAdapter
    public final void u(c72 c72, int i, boolean z) {
        x62 x62;
        c72 c722 = c72;
        Intrinsics.checkNotNullParameter(c722, "holder");
        if (z) {
            this.o.m0(false, i, c722.f13625a);
            okh okh = c722.h;
            if (okh.f8096a == i) {
                okh.b.set(c722.f13625a);
            }
        }
        ybm invoke = this.p.invoke();
        if (i < 0) {
            invoke.getClass();
            x62 = null;
        } else {
            x62[] x62Arr = invoke.c;
            x62 = x62Arr[i % x62Arr.length];
        }
        if (x62 != null) {
            c722.k = x62;
        }
    }

    /* Return type fixed from 'com.oplus.gallery.business_lib.timeline.diff.ElementHolder' to match base method */
    @Override // com.oplus.gallery.business_lib.timeline.diff.ElementAdapter
    public final c72 v(int i) {
        c72 c72 = new c72();
        this.o.m0(false, i, c72.f13625a);
        return c72;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.gallery.business_lib.timeline.diff.ElementHolder] */
    @Override // com.oplus.gallery.business_lib.timeline.diff.ElementAdapter
    public final void w(c72 c72) {
        c72 c722 = c72;
        Intrinsics.checkNotNullParameter(c722, "holder");
        super.w(c722);
        c722.k = null;
    }
}
