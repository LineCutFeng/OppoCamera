package com.oplus.gallery.business_lib.timeline.viewmodel;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import androidx.annotation.VisibleForTesting;
import com.oplus.aiunit.vision.afi;
import com.oplus.aiunit.vision.k90;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mtk;
import com.oplus.aiunit.vision.ntk;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.uo4;
import com.oplus.aiunit.vision.vam;
import com.oplus.aiunit.vision.w65;
import com.oplus.aiunit.vision.wr3;
import com.oplus.aiunit.vision.x8j;
import com.oplus.aiunit.vision.ybm;
import com.oplus.aiunit.vision.zt4;
import com.oplus.aiunit.vision.zvk;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.business_lib.timeline.viewmodel.a;
import com.oplus.gallery.foundation.cvimageprocess.autocrop.CropRatio;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* compiled from: SlotSlidingWindow.kt */
@SourceDebugExtension({"SMAP\nSlotSlidingWindow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotSlidingWindow.kt\ncom/oplus/gallery/business_lib/timeline/viewmodel/SlotSlidingWindow\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,219:1\n1#2:220\n1855#3,2:221\n*S KotlinDebug\n*F\n+ 1 SlotSlidingWindow.kt\ncom/oplus/gallery/business_lib/timeline/viewmodel/SlotSlidingWindow\n*L\n181#1:221,2\n*E\n"})
/* loaded from: classes8.dex */
public class f extends a implements a.c {
    public static final /* synthetic */ int D = 0;
    public final String B;
    public final int C;

    /* compiled from: SlotSlidingWindow.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ List<Integer> $bingoList;
        final /* synthetic */ long $start;
        final /* synthetic */ f this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(f fVar, List<Integer> list, long j) {
            super(0);
            this.this$0 = fVar;
            this.$bingoList = list;
            this.$start = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("findFakeBitmap. visibleRange=");
            sb.append(this.this$0.v.f1913a);
            sb.append(", bingoList=");
            String arrays = Arrays.toString(CollectionsKt.toIntArray(this.$bingoList));
            Intrinsics.checkNotNullExpressionValue(arrays, "toString(...)");
            sb.append(arrays);
            sb.append(", consume=");
            long j = this.$start;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* compiled from: SlotSlidingWindow.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ IntRange $range;
        final /* synthetic */ IntRange $searchRange;
        final /* synthetic */ f this$0;

        /* compiled from: SlotSlidingWindow.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ int $buildCount;
            final /* synthetic */ IntRange $range;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i, IntRange intRange) {
                super(0);
                this.$buildCount = i;
                this.$range = intRange;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onContentChanged. buildCount=" + this.$buildCount + ", reloadRange=" + this.$range;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(f fVar, IntRange intRange, IntRange intRange2) {
            super(0);
            this.this$0 = fVar;
            this.$searchRange = intRange;
            this.$range = intRange2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            kg8.c(this.this$0.s(), 3, new a(this.this$0.g(this.$searchRange), this.$range));
        }
    }

    /* compiled from: SlotSlidingWindow.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ int $buildCount;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i) {
            super(0);
            this.$buildCount = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onForeground. timeNodeChanged. buildCount=" + this.$buildCount;
        }
    }

    /* compiled from: SlotSlidingWindow.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ IntRange $itemRange;
        final /* synthetic */ f this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(IntRange intRange, f fVar) {
            super(0);
            this.$itemRange = intRange;
            this.this$0 = fVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setPreVisibleRange. invalid visible,visible:" + this.$itemRange + ",totalSize:" + this.this$0.j;
        }
    }

    /* compiled from: SlotSlidingWindow.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ f this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(f fVar) {
            super(0);
            this.this$0 = fVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setPreVisibleRange. newLayout, newVisibleRange:" + this.this$0.v.f1913a + ", newActiveRange:" + this.this$0.v.b + ", newCacheRange:" + this.this$0.v.c + ", ";
        }
    }

    /* compiled from: SlotSlidingWindow.kt */
    /* renamed from: com.oplus.gallery.business_lib.timeline.viewmodel.f$f  reason: collision with other inner class name */
    /* loaded from: classes8.dex */
    public static final class C0689f extends Lambda implements Function0<String> {
        final /* synthetic */ IntRange $itemRange;
        final /* synthetic */ f this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public C0689f(IntRange intRange, f fVar) {
            super(0);
            this.$itemRange = intRange;
            this.this$0 = fVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setVisibleRange. invalid visible,visible:" + this.$itemRange + ",totalSize:" + this.this$0.j;
        }
    }

    /* compiled from: SlotSlidingWindow.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<Unit> {
        final /* synthetic */ IntRange $oldActiveRange;
        final /* synthetic */ f this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(f fVar, IntRange intRange) {
            super(0);
            this.this$0 = fVar;
            this.$oldActiveRange = intRange;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            f fVar = this.this$0;
            fVar.l(fVar.v.b, this.$oldActiveRange);
        }
    }

    /* compiled from: SlotSlidingWindow.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ IntRange $oldActiveRange;
        final /* synthetic */ IntRange $oldCacheRange;
        final /* synthetic */ IntRange $oldVisibleRange;
        final /* synthetic */ f this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(f fVar, IntRange intRange, IntRange intRange2, IntRange intRange3) {
            super(0);
            this.this$0 = fVar;
            this.$oldVisibleRange = intRange;
            this.$oldActiveRange = intRange2;
            this.$oldCacheRange = intRange3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setVisibleRange. isForeground:" + this.this$0.q + ", newVisibleRange:" + this.this$0.v.f1913a + ", newActiveRange:" + this.this$0.v.b + ", newCacheRange:" + this.this$0.v.c + ", oldVisibleRange:" + this.$oldVisibleRange + ", oldActiveRange:" + this.$oldActiveRange + ", oldCacheRange:" + this.$oldCacheRange;
        }
    }

    /* compiled from: SlotSlidingWindow.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ IntRange $activeRange;
        final /* synthetic */ IntRange $itemRange;
        final /* synthetic */ f this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(IntRange intRange, f fVar, IntRange intRange2) {
            super(0);
            this.$itemRange = intRange;
            this.this$0 = fVar;
            this.$activeRange = intRange2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "updateActiveRange. visibleRange:" + this.$itemRange + ", oldActiveRange:" + this.this$0.v.b + ", newActiveRange:" + this.$activeRange;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f(x8j x8j, Function0<? extends com.oplus.gallery.framework.abilities.data.model.a<qlc>> function0, boolean z) {
        super(x8j, function0, z);
        Intrinsics.checkNotNullParameter(x8j, "swConfig");
        Intrinsics.checkNotNullParameter(function0, "onModelGetter");
        this.B = "TIMELINE.SlotSlidingWindow#" + x8j.f12011a;
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        this.C = context.getColor(R$color.common_transparent);
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.a
    public void D() {
        super.D();
        if (t().g) {
            t().g = false;
            g(this.v.f1913a);
            Handler n = n();
            if (n != null) {
                n.post(new uo4(this, 1));
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.a
    public final void K(IntRange intRange, IntRange intRange2, IntRange intRange3) {
        Intrinsics.checkNotNullParameter(intRange, "itemRange");
        Intrinsics.checkNotNullParameter(intRange2, "blockRange");
        Intrinsics.checkNotNullParameter(intRange3, "nodeRange");
        if (w65.j(intRange) || w65.k(intRange) > this.f13679a.h || intRange.getLast() > this.j - 1) {
            kg8.H(s(), 3, new d(intRange, this));
            return;
        }
        kg8.c(s(), 3, new e(this));
        afi afi = this.v;
        afi.getClass();
        Intrinsics.checkNotNullParameter(intRange, "<set-?>");
        afi.f1913a = intRange;
        Q(intRange, intRange2, intRange3);
        this.s.f(afi.f1913a, afi.b);
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.a
    public void L(IntRange intRange, IntRange intRange2, IntRange intRange3) {
        b bVar;
        Intrinsics.checkNotNullParameter(intRange, "itemRange");
        Intrinsics.checkNotNullParameter(intRange2, "blockRange");
        Intrinsics.checkNotNullParameter(intRange3, "nodeRange");
        if (!w65.j(intRange) && w65.k(intRange) <= this.f13679a.h) {
            boolean z = true;
            if (intRange.getLast() <= this.j - 1) {
                afi afi = this.v;
                IntRange intRange4 = afi.f1913a;
                IntRange intRange5 = afi.b;
                IntRange intRange6 = afi.c;
                Intrinsics.checkNotNullParameter(intRange, "<set-?>");
                afi.f1913a = intRange;
                Q(intRange, intRange2, intRange3);
                this.s.f(afi.f1913a, afi.b);
                if (!this.q) {
                    mtk mtk = this.g;
                    if (mtk == null || !mtk.j(this)) {
                        z = false;
                    }
                    if (!z) {
                        l(afi.f1913a, intRange4);
                        if (w65.i(afi.f1913a, intRange4) && (bVar = this.r) != null) {
                            bVar.invoke((b) this);
                        }
                        I();
                        kg8.c(s(), 3, new h(this, intRange4, intRange5, intRange6));
                        return;
                    }
                }
                J(new g(this, intRange5));
                if (w65.i(afi.f1913a, intRange4)) {
                    bVar.invoke((b) this);
                }
                I();
                kg8.c(s(), 3, new h(this, intRange4, intRange5, intRange6));
                return;
            }
        }
        kg8.H(s(), 3, new C0689f(intRange, this));
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.a
    public boolean O() {
        boolean z;
        Bundle specifiedCount = p().getSpecifiedCount();
        if (this.k.getInt("key_image_count") == specifiedCount.getInt("key_image_count") && this.k.getInt("key_video_count") == specifiedCount.getInt("key_video_count")) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            Intrinsics.checkNotNullParameter(specifiedCount, "<set-?>");
            this.k = specifiedCount;
        }
        return z;
    }

    public final void P(List<String> list, boolean z) {
        a.e eVar;
        ArrayList a2 = k90.a(list, "types");
        long currentTimeMillis = System.currentTimeMillis();
        Iterator<Integer> it = this.v.f1913a.iterator();
        while (it.hasNext()) {
            int nextInt = ((IntIterator) it).nextInt();
            vam u = u(nextInt);
            if (u != null && (eVar = u.e) != null && eVar.c == null && eVar.m == null) {
                a.d dVar = null;
                if (z) {
                    a.b bVar = this.w;
                    if (bVar != null) {
                        dVar = bVar.b(list, u.getId(), eVar.l);
                    }
                    eVar.m = dVar;
                } else {
                    a.b bVar2 = this.w;
                    if (bVar2 != null) {
                        dVar = bVar2.a(list, nextInt, eVar.l);
                    }
                    eVar.m = dVar;
                }
                if (eVar.m != null) {
                    a2.add(Integer.valueOf(nextInt));
                }
            }
        }
        kg8.c(s(), 3, new a(this, a2, currentTimeMillis));
    }

    @VisibleForTesting(otherwise = 2)
    public void Q(IntRange intRange, IntRange intRange2, IntRange intRange3) {
        Intrinsics.checkNotNullParameter(intRange, "itemRange");
        Intrinsics.checkNotNullParameter(intRange2, "blockRange");
        Intrinsics.checkNotNullParameter(intRange3, "nodeRange");
        IntRange a2 = ntk.a(intRange, this.f13679a.h, this.j);
        kg8.c(s(), 3, new i(intRange, this, a2));
        afi afi = this.v;
        if (w65.i(afi.b, a2)) {
            Intrinsics.checkNotNullParameter(a2, "<set-?>");
            afi.b = a2;
            M(a2);
        }
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.a.c
    public final a.d a(String str, CropRatio cropRatio) {
        a.e eVar;
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(str, "path");
        Intrinsics.checkNotNullParameter(cropRatio, "cropRatio");
        Intrinsics.checkNotNullParameter(str, "id");
        ybm t = t();
        t.getClass();
        Intrinsics.checkNotNullParameter(str, "id");
        vam vam = (vam) t.j.get(str);
        if (vam == null || (eVar = vam.e) == null || !Intrinsics.areEqual(eVar.e.b.toString(), str) || eVar.l != cropRatio || (bitmap = eVar.c) == null) {
            return null;
        }
        Intrinsics.checkNotNull(bitmap);
        return new a.d(bitmap, null);
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.a.c
    public final a.d b(int i2, CropRatio cropRatio) {
        a.e eVar;
        boolean z;
        zvk p;
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(cropRatio, "cropRatio");
        vam u = u(i2);
        if (u == null || (eVar = u.e) == null) {
            return null;
        }
        if (eVar.d == i2 && eVar.l == cropRatio) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            eVar = null;
        }
        if (eVar == null || (p = eVar.p()) == null || (bitmap = p.f13158a) == null) {
            return null;
        }
        return new a.d(bitmap, p.a());
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.a
    public final boolean h(int i2) {
        String str;
        CropRatio cropRatio;
        a.d dVar;
        a.e eVar;
        a.e eVar2;
        vam u = u(i2);
        a.d dVar2 = null;
        if (u != null) {
            str = u.getId();
        } else {
            str = null;
        }
        vam u2 = u(i2);
        if (u2 == null || (eVar2 = u2.e) == null) {
            cropRatio = null;
        } else {
            cropRatio = eVar2.l;
        }
        if (cropRatio != null) {
            dVar = b(i2, cropRatio);
        } else {
            dVar = null;
        }
        boolean h2 = super.h(i2);
        vam u3 = u(i2);
        if (u3 != null) {
            if (!Intrinsics.areEqual(u3.getId(), str)) {
                u3 = null;
            }
            if (!(u3 == null || (eVar = u3.e) == null)) {
                if (eVar.l == cropRatio) {
                    dVar2 = dVar;
                }
                eVar.m = dVar2;
            }
        }
        return h2;
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.a
    public final void k(PrintWriter printWriter) {
        Intrinsics.checkNotNullParameter(printWriter, "writer");
        printWriter.println("-------------- Dump Type." + this.f13679a + " start --------------");
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.a
    public boolean q() {
        if (!this.q || !t().i) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.a
    public final int r() {
        return this.C;
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.a
    public String s() {
        return this.B;
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.a
    public final void z(IntRange intRange) {
        IntRange intRange2;
        Intrinsics.checkNotNullParameter(intRange, "range");
        boolean z = this.q;
        afi afi = this.v;
        if (!z) {
            mtk mtk = this.g;
            boolean z2 = false;
            if (mtk != null && mtk.j(this)) {
                z2 = true;
            }
            if (!z2) {
                intRange2 = w65.h(intRange, afi.f1913a);
                J(new b(this, intRange2, intRange));
                I();
            }
        }
        intRange2 = w65.h(intRange, afi.b);
        J(new b(this, intRange2, intRange));
        I();
    }
}
