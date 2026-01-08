package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.oplus.gallery.business_lib.timeline.layout.BaseLayouter;
import com.oplus.gallery.business_lib.timeline.view.TimelineView;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PickedMonthPresentation.kt */
@SourceDebugExtension({"SMAP\nPickedMonthPresentation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PickedMonthPresentation.kt\ncom/oplus/gallery/timelinepage/presentation/PickedMonthPresentation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,167:1\n1#2:168\n1855#3,2:169\n215#4,2:171\n*S KotlinDebug\n*F\n+ 1 PickedMonthPresentation.kt\ncom/oplus/gallery/timelinepage/presentation/PickedMonthPresentation\n*L\n117#1:169,2\n138#1:171,2\n*E\n"})
/* loaded from: classes10.dex */
public final class f6h extends cw1<c6h, h6h> {
    public final String R;
    public b6h S;
    public xs7 U;
    public final e6h T = new e6h(this);
    public final v6h V = new v6h(-1);
    public final boolean W = true;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f6h(glb glb, LifecycleCoroutineScope lifecycleCoroutineScope) {
        super(glb, lifecycleCoroutineScope);
        Intrinsics.checkNotNullParameter(glb, "layoutConfig");
        Intrinsics.checkNotNullParameter(lifecycleCoroutineScope, "coroutineScope");
        this.R = "TIMELINE.PickedMonthPresentation#" + glb.f4628a;
    }

    @Override // com.oplus.aiunit.vision.cw1, com.oplus.aiunit.vision.jt1
    public final void A() {
        super.A();
        o().h(this.T);
        Context context = o().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        b6h b6h = new b6h(context, this.i);
        this.d.add(b6h);
        this.S = b6h;
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [com.oplus.gallery.business_lib.timeline.layout.BaseLayouter] */
    /* JADX WARN: Type inference failed for: r4v2, types: [com.oplus.gallery.business_lib.timeline.layout.BaseLayouter] */
    @Override // com.oplus.aiunit.vision.jt1
    public final qna D(jt1<?> jt1, int i, int i2) {
        Intrinsics.checkNotNullParameter(jt1, TypedValues.AttributesType.S_TARGET);
        if (i == -1 || i2 == -1) {
            return new awk(i(), jt1.i());
        }
        if (Intrinsics.areEqual(jt1.i.f4628a, "PICKED_YEAR")) {
            return new o6h(this, jt1, false);
        }
        if (Intrinsics.areEqual(jt1.i.f4628a, "PICKED_DAY")) {
            return new n6h(this, jt1, false);
        }
        if (CollectionsKt.listOf((Object[]) new String[]{"YEAR", "MONTH", "DAY_MORE_COL", "DAY", "DAY_LESS_COL"}).contains(jt1.i.f4628a)) {
            return new f4h(this, jt1, 0, true);
        }
        return new awk(i(), jt1.i());
    }

    @Override // com.oplus.aiunit.vision.cw1, com.oplus.aiunit.vision.jt1
    public final void J(boolean z) {
        kg8.K(this.R, "setRevertLayoutDirection. PickedMonthPresentation don't support revertLayoutDirection, skip.", null);
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final boolean K() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final boolean L() {
        return false;
    }

    /* Return type fixed from 'com.oplus.gallery.business_lib.timeline.draw.BaseSlotDrawer' to match base method */
    @Override // com.oplus.aiunit.vision.cw1
    public final h6h Y() {
        Context context = o().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        h6h h6h = new h6h(context);
        this.d.add(h6h);
        return h6h;
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final boolean j() {
        return this.W;
    }

    @Override // com.oplus.aiunit.vision.cw1, com.oplus.aiunit.vision.jt1
    public final boolean k() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final String m() {
        return this.R;
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final BaseLayouter t() {
        return new c6h(this.i, new d6h(this), this.D);
    }

    @Override // com.oplus.aiunit.vision.cw1, com.oplus.aiunit.vision.jt1
    public final void v() {
        TimelineView o = o();
        o.getClass();
        e6h e6h = this.T;
        Intrinsics.checkNotNullParameter(e6h, "listener");
        o.d0.remove(e6h);
        super.v();
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final void w(Canvas canvas) {
        Pair<gam, ? extends is1> pair;
        gam first;
        Pair<gam, ? extends is1> pair2;
        is1 is1;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Z(canvas);
        Iterator it = T().d.iterator();
        while (it.hasNext()) {
            f95 f95 = (f95) it.next();
            if (!(T().z(f95) || (pair = f95.k) == null || (first = pair.getFirst()) == null || (pair2 = f95.k) == null || (is1 = (is1) pair2.getSecond()) == null)) {
                Rect rect = is1.c;
                rect.set(f95.f13625a);
                rect.offset(0, -((c6h) i()).A);
                b6h b6h = this.S;
                if (b6h != null) {
                    b6h.f(canvas, first, is1, 1.0f);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final void y(Canvas canvas) {
        ow1 ow1;
        float f;
        gam g;
        b6h b6h;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        qna qna = this.n;
        d95 d95 = null;
        if (qna instanceof ow1) {
            ow1 = (ow1) qna;
        } else {
            ow1 = null;
        }
        if (ow1 != null) {
            LinkedHashMap<Integer, d95> linkedHashMap = ow1.e;
            Iterator<Map.Entry<Integer, d95>> it = linkedHashMap.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                d95 value = it.next().getValue();
                if (value != null) {
                    d95 = value;
                    break;
                }
            }
            if (d95 != null) {
                f = d95.b;
            } else {
                f = 1.0f;
            }
            kq1 kq1 = this.V;
            kq1.f6426a = f;
            S(canvas, kq1);
            for (Map.Entry<Integer, d95> entry : linkedHashMap.entrySet()) {
                int intValue = entry.getKey().intValue();
                d95 value2 = entry.getValue();
                if (!(X(value2) || (g = n().g(intValue)) == null || (b6h = this.S) == null)) {
                    b6h.g(canvas, g, value2);
                }
            }
        }
    }
}
