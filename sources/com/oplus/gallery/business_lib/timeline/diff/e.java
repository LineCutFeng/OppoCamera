package com.oplus.gallery.business_lib.timeline.diff;

import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.oplus.aiunit.vision.mbb;
import com.oplus.aiunit.vision.okh;
import com.oplus.aiunit.vision.vam;
import com.oplus.aiunit.vision.ybm;
import com.oplus.gallery.business_lib.timeline.diff.c;
import com.oplus.gallery.business_lib.timeline.layout.BaseLayouter;
import com.oplus.gallery.business_lib.timeline.view.TimelineView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* compiled from: ItemAdapter.kt */
@SourceDebugExtension({"SMAP\nItemAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ItemAdapter.kt\ncom/oplus/gallery/business_lib/timeline/diff/ItemAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,112:1\n1#2:113\n*E\n"})
/* loaded from: classes8.dex */
public final class e extends ElementAdapter<mbb> {
    public final BaseLayouter o;
    public final Function0<ybm> p;
    public final String q;
    public final int r;
    public final int s;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e(TimelineView timelineView, boolean z, BaseLayouter baseLayouter, Function0 function0) {
        super(timelineView, z);
        Intrinsics.checkNotNullParameter(timelineView, "targetView");
        Intrinsics.checkNotNullParameter(baseLayouter, "layouter");
        Intrinsics.checkNotNullParameter(function0, "timelineInfoGetter");
        this.o = baseLayouter;
        this.p = function0;
        this.q = "TIMELINE.ItemAdapter." + baseLayouter.d;
        int i = baseLayouter.d.d * 1;
        this.r = i;
        this.s = i;
    }

    public final IntRange C(IntRange intRange, int i, int i2) {
        Intrinsics.checkNotNullParameter(intRange, "range");
        if (intRange.isEmpty()) {
            return IntRange.Companion.getEMPTY();
        }
        return new IntRange(RangesKt.coerceAtLeast(intRange.getFirst() - i, 0), RangesKt.coerceAtMost(intRange.getLast() + i2, this.o.b() - 1));
    }

    @Override // com.oplus.gallery.business_lib.timeline.diff.c.a
    public final void b(ElementHolder elementHolder, float f) {
        mbb mbb = (mbb) elementHolder;
        Intrinsics.checkNotNullParameter(mbb, "holder");
        mbb.b = f;
        float f2 = (f * 0.3f) + 0.7f;
        mbb.e = f2;
        mbb.f = f2;
    }

    @Override // com.oplus.gallery.business_lib.timeline.diff.c.a
    public final void i(ElementHolder elementHolder, float f) {
        mbb mbb = (mbb) elementHolder;
        Intrinsics.checkNotNullParameter(mbb, "holder");
        mbb.b = 1.0f - f;
        float f2 = 1.0f - (f * 0.3f);
        mbb.e = f2;
        mbb.f = f2;
    }

    @Override // com.oplus.gallery.business_lib.timeline.diff.c.a
    public final void j(ElementHolder elementHolder, float f) {
        mbb mbb = (mbb) elementHolder;
        Intrinsics.checkNotNullParameter(mbb, "holder");
        COUIMoveEaseInterpolator cOUIMoveEaseInterpolator = c.l;
        c.b.a(mbb.h.b, mbb.i.b, f, mbb.f13625a);
    }

    @Override // com.oplus.gallery.business_lib.timeline.diff.ElementAdapter
    public final String m() {
        return this.q;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.gallery.business_lib.timeline.diff.ElementHolder] */
    @Override // com.oplus.gallery.business_lib.timeline.diff.ElementAdapter
    public final boolean p(mbb mbb) {
        mbb mbb2 = mbb;
        Intrinsics.checkNotNullParameter(mbb2, "holder");
        int i = this.o.A;
        IntRange intRange = new IntRange(i, this.f13624a.getHeight() + i);
        if (ElementAdapter.o(mbb2.f13625a, intRange) || ElementAdapter.o(mbb2.h.b, intRange) || ElementAdapter.o(mbb2.i.b, intRange)) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.gallery.business_lib.timeline.diff.ElementAdapter
    public final int q() {
        return this.o.b();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.gallery.business_lib.timeline.diff.ElementHolder, int, boolean] */
    @Override // com.oplus.gallery.business_lib.timeline.diff.ElementAdapter
    public final void u(mbb mbb, int i, boolean z) {
        mbb mbb2 = mbb;
        Intrinsics.checkNotNullParameter(mbb2, "holder");
        if (z) {
            this.o.N(false, i, mbb2.f13625a);
            okh okh = mbb2.h;
            if (okh.f8096a == i) {
                okh.b.set(mbb2.f13625a);
            }
        }
        vam e = this.p.invoke().e(i);
        if (e != null) {
            mbb2.k = e;
        }
    }

    /* Return type fixed from 'com.oplus.gallery.business_lib.timeline.diff.ElementHolder' to match base method */
    @Override // com.oplus.gallery.business_lib.timeline.diff.ElementAdapter
    public final mbb v(int i) {
        mbb mbb = new mbb();
        this.o.N(false, i, mbb.f13625a);
        return mbb;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.gallery.business_lib.timeline.diff.ElementHolder] */
    @Override // com.oplus.gallery.business_lib.timeline.diff.ElementAdapter
    public final void w(mbb mbb) {
        mbb mbb2 = mbb;
        Intrinsics.checkNotNullParameter(mbb2, "holder");
        super.w(mbb2);
        mbb2.k = null;
    }
}
