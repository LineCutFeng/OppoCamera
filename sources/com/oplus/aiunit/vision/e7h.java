package com.oplus.aiunit.vision;

import com.customer.feedback.sdk.model.RequestData;
import com.oplus.aiunit.vision.qtl;
import com.oplus.aiunit.vision.ybm;
import com.oplus.gallery.business_lib.model.data.base.timeline.TimeNodeType;
import com.oplus.gallery.business_lib.timeline.viewmodel.a;
import com.oplus.gallery.business_lib.timeline.viewmodel.f;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import org.apache.commons.io.FilenameUtils;

/* compiled from: PickedYearSlidingWindow.kt */
@SourceDebugExtension({"SMAP\nPickedYearSlidingWindow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PickedYearSlidingWindow.kt\ncom/oplus/gallery/timelinepage/slidingwindow/PickedYearSlidingWindow\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,153:1\n1#2:154\n*E\n"})
/* loaded from: classes10.dex */
public final class e7h extends f implements ybm.b {
    public final String E;
    public final boolean F = true;
    public IntRange G;
    public IntRange H;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e7h(x8j x8j, uem uem, boolean z) {
        super(x8j, uem, z);
        Intrinsics.checkNotNullParameter(x8j, "swConfig");
        Intrinsics.checkNotNullParameter(uem, "onModelGetter");
        this.E = "TIMELINE.PickedYearSlidingWindow#" + x8j.f12011a;
        IntRange.Companion companion = IntRange.Companion;
        this.G = companion.getEMPTY();
        this.H = companion.getEMPTY();
        t().p = this;
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.a
    public final ttl<a.e> A() {
        return new l7h(this.f13679a.f12011a);
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.f, com.oplus.gallery.business_lib.timeline.viewmodel.a
    public final void D() {
        super.D();
        P(CollectionsKt.listOf("PICKED_MONTH"), false);
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.a
    public final void E(com.oplus.gallery.framework.abilities.data.model.a<qlc> aVar) {
        Intrinsics.checkNotNullParameter(aVar, RequestData.TYPE_MODEL);
        Intrinsics.checkNotNullParameter(aVar, RequestData.TYPE_MODEL);
        aVar.setPositiveOrder(w());
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.a
    public final void F(boolean z) {
        super.F(z);
        p().setPositiveOrder(z);
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.a
    public final void N(ExtraMap extraMap, qlc qlc) {
        Intrinsics.checkNotNullParameter(extraMap, "map");
        super.N(extraMap, qlc);
        if (qlc != null) {
            long q = qlc.q();
            TimeNodeType timeNodeType = TimeNodeType.YEAR;
            a.z.getClass();
            extraMap.put("slotTitle", a.C0684a.a(q, timeNodeType));
            extraMap.put("slotSubTitle", a.C0684a.a(qlc.q(), TimeNodeType.MONTH));
        }
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.f
    public final void Q(IntRange intRange, IntRange intRange2, IntRange intRange3) {
        int i;
        int i2;
        IntRange intRange4;
        IntRange intRange5;
        Intrinsics.checkNotNullParameter(intRange, "itemRange");
        Intrinsics.checkNotNullParameter(intRange2, "blockRange");
        Intrinsics.checkNotNullParameter(intRange3, "nodeRange");
        int last = (intRange.getLast() + intRange.getFirst()) / 2;
        this.G = intRange3;
        this.H = ntk.a(intRange3, w65.k(intRange3) * 3, t().n);
        gam g = t().g(this.H.getFirst());
        if (g == null || (intRange5 = g.e) == null) {
            i = 0;
        } else {
            i = intRange5.getFirst();
        }
        x8j x8j = this.f13679a;
        int coerceAtLeast = RangesKt.coerceAtLeast(i, last - (x8j.h / 2));
        gam g2 = t().g(this.H.getLast());
        if (g2 == null || (intRange4 = g2.e) == null) {
            i2 = this.j;
        } else {
            i2 = intRange4.getLast();
        }
        int coerceAtMost = RangesKt.coerceAtMost(i2, (x8j.h / 2) + last);
        afi afi = this.v;
        if (w65.i(afi.b, new IntRange(coerceAtLeast, coerceAtMost))) {
            kg8.e(this.E, "updateActiveRange. nodeRange=" + intRange3 + ", activeNodeRange=" + this.H + ", oldActiveRange=" + afi.b + ", activeRange=" + new IntRange(coerceAtLeast, coerceAtMost), null);
            IntRange intRange6 = new IntRange(coerceAtLeast, coerceAtMost);
            Intrinsics.checkNotNullParameter(intRange6, "<set-?>");
            afi.b = intRange6;
            M(intRange6);
            R();
        }
    }

    public final void R() {
        ArrayList arrayList;
        boolean z;
        gam g;
        if (w65.j(this.H)) {
            kg8.o(this.E, "updateThumbTaskOrder. invalid activeNodeRange:" + this.H + FilenameUtils.EXTENSION_SEPARATOR, null);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        IntRange intRange = this.G;
        int first = intRange.getFirst();
        int last = intRange.getLast();
        if (first <= last) {
            while (true) {
                gam g2 = t().g(first);
                if (g2 != null) {
                    arrayList2.add(Integer.valueOf(g2.l));
                }
                if (first == last) {
                    break;
                }
                first++;
            }
        }
        IntRange intRange2 = this.H;
        int first2 = intRange2.getFirst();
        int last2 = intRange2.getLast();
        if (first2 <= last2) {
            while (true) {
                IntRange intRange3 = this.G;
                int first3 = intRange3.getFirst();
                if (first2 > intRange3.getLast() || first3 > first2) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z && (g = t().g(first2)) != null) {
                    arrayList2.add(Integer.valueOf(g.l));
                }
                if (first2 == last2) {
                    break;
                }
                first2++;
            }
        }
        kg8.e(this.E, "updateThumbTaskOrder -> add cover index to list " + arrayList2, null);
        gam g3 = t().g(t().o);
        if (g3 != null && g3.j > 1) {
            int first4 = g3.l - g3.e.getFirst();
            int i = g3.j + first4;
            if (first4 <= i) {
                while (true) {
                    int first5 = (first4 % g3.j) + g3.e.getFirst();
                    if (!arrayList2.contains(Integer.valueOf(first5))) {
                        arrayList = arrayList2;
                    } else {
                        arrayList = null;
                    }
                    if (arrayList != null) {
                        arrayList.add(Integer.valueOf(first5));
                    }
                    if (first4 == i) {
                        break;
                    }
                    first4++;
                }
            }
            kg8.e(this.E, "updateThumbTaskOrder -> add focus time node index to list " + arrayList2, null);
        }
        ttl<a.e> ttl = this.s;
        Intrinsics.checkNotNull(ttl, "null cannot be cast to non-null type com.oplus.gallery.timelinepage.slidingwindow.PickedYearThumbTaskMapManager");
        l7h l7h = (l7h) ttl;
        l7h.getClass();
        Intrinsics.checkNotNullParameter(arrayList2, "list");
        synchronized (l7h.i) {
            l7h.i.clear();
            l7h.i.addAll(arrayList2);
        }
        if (l7h.f9164a.compareAndSet(false, true)) {
            kg8.e("PickedYearThumbTaskManager", "setOrderList -> on task changed.", null);
            qtl.a aVar = l7h.b;
            if (aVar != null) {
                aVar.a();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ybm.b
    public final void e() {
        R();
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.f, com.oplus.gallery.business_lib.timeline.viewmodel.a
    public final boolean q() {
        return this.F;
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.f, com.oplus.gallery.business_lib.timeline.viewmodel.a
    public final String s() {
        return this.E;
    }
}
