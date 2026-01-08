package com.oplus.gallery.business_lib.timeline.diff;

import android.graphics.Rect;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.oplus.aiunit.vision.f95;
import com.oplus.aiunit.vision.gam;
import com.oplus.aiunit.vision.is1;
import com.oplus.aiunit.vision.okh;
import com.oplus.aiunit.vision.ybm;
import com.oplus.gallery.business_lib.timeline.diff.c;
import com.oplus.gallery.business_lib.timeline.layout.BaseLayouter;
import com.oplus.gallery.business_lib.timeline.view.TimelineView;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* compiled from: DecorationAdapter.kt */
@SourceDebugExtension({"SMAP\nDecorationAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DecorationAdapter.kt\ncom/oplus/gallery/business_lib/timeline/diff/DecorationAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,99:1\n1#2:100\n*E\n"})
/* loaded from: classes8.dex */
public final class b extends ElementAdapter<f95> {
    public final BaseLayouter o;
    public final Function0<ybm> p;
    public final String q = "TIMELINE.TitleAdapter";
    public final Rect r = new Rect();

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(TimelineView timelineView, boolean z, BaseLayouter baseLayouter, Function0 function0) {
        super(timelineView, z);
        Intrinsics.checkNotNullParameter(timelineView, "targetView");
        Intrinsics.checkNotNullParameter(baseLayouter, "layouter");
        Intrinsics.checkNotNullParameter(function0, "timelineInfoGetter");
        this.o = baseLayouter;
        this.p = function0;
    }

    public final IntRange C(IntRange intRange) {
        Intrinsics.checkNotNullParameter(intRange, "itemRange");
        if (intRange.isEmpty()) {
            return IntRange.Companion.getEMPTY();
        }
        int first = intRange.getFirst();
        BaseLayouter baseLayouter = this.o;
        return new IntRange(baseLayouter.J(first), baseLayouter.J(intRange.getLast()));
    }

    @Override // com.oplus.gallery.business_lib.timeline.diff.c.a
    public final void b(ElementHolder elementHolder, float f) {
        f95 f95 = (f95) elementHolder;
        Intrinsics.checkNotNullParameter(f95, "holder");
        f95.b = f;
    }

    @Override // com.oplus.gallery.business_lib.timeline.diff.c.a
    public final void i(ElementHolder elementHolder, float f) {
        f95 f95 = (f95) elementHolder;
        Intrinsics.checkNotNullParameter(f95, "holder");
        f95.b = 1.0f - f;
    }

    @Override // com.oplus.gallery.business_lib.timeline.diff.c.a
    public final void j(ElementHolder elementHolder, float f) {
        f95 f95 = (f95) elementHolder;
        Intrinsics.checkNotNullParameter(f95, "holder");
        COUIMoveEaseInterpolator cOUIMoveEaseInterpolator = c.l;
        c.b.a(f95.h.b, f95.i.b, f, f95.f13625a);
    }

    @Override // com.oplus.gallery.business_lib.timeline.diff.ElementAdapter
    public final String m() {
        return this.q;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.gallery.business_lib.timeline.diff.ElementHolder] */
    @Override // com.oplus.gallery.business_lib.timeline.diff.ElementAdapter
    public final boolean p(f95 f95) {
        f95 f952 = f95;
        Intrinsics.checkNotNullParameter(f952, "holder");
        int i = this.o.A;
        IntRange intRange = new IntRange(i, this.f13624a.getHeight() + i);
        if (ElementAdapter.o(f952.f13625a, intRange) || ElementAdapter.o(f952.h.b, intRange) || ElementAdapter.o(f952.i.b, intRange)) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.gallery.business_lib.timeline.diff.ElementAdapter
    public final int q() {
        return this.o.c();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.gallery.business_lib.timeline.diff.ElementHolder, int, boolean] */
    @Override // com.oplus.gallery.business_lib.timeline.diff.ElementAdapter
    public final void u(f95 f95, int i, boolean z) {
        f95 f952 = f95;
        Intrinsics.checkNotNullParameter(f952, "holder");
        BaseLayouter baseLayouter = this.o;
        is1 i2 = baseLayouter.i(i);
        if (i2 != null) {
            if (z) {
                Rect rect = this.r;
                baseLayouter.O(false, i, rect);
                i2.c.set(rect);
                f952.f13625a.set(rect);
                okh okh = f952.h;
                if (okh.f8096a == i) {
                    okh.b.set(f952.f13625a);
                }
            }
            gam g = this.p.invoke().g(i);
            if (g != null) {
                if (i2.f5616a != -1) {
                    f952.k = new Pair<>(g, i2);
                } else {
                    f952.k = null;
                }
            }
        }
    }

    /* Return type fixed from 'com.oplus.gallery.business_lib.timeline.diff.ElementHolder' to match base method */
    @Override // com.oplus.gallery.business_lib.timeline.diff.ElementAdapter
    public final f95 v(int i) {
        f95 f95 = new f95();
        BaseLayouter baseLayouter = this.o;
        is1 i2 = baseLayouter.i(i);
        if (i2 != null) {
            Rect rect = this.r;
            baseLayouter.O(false, i, rect);
            i2.c.set(rect);
            f95.f13625a.set(rect);
        }
        return f95;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.gallery.business_lib.timeline.diff.ElementHolder] */
    @Override // com.oplus.gallery.business_lib.timeline.diff.ElementAdapter
    public final void w(f95 f95) {
        f95 f952 = f95;
        Intrinsics.checkNotNullParameter(f952, "holder");
        super.w(f952);
        f952.k = null;
    }
}
