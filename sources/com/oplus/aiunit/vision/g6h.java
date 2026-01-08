package com.oplus.aiunit.vision;

import com.baidu.platform.comapi.map.MapController;
import com.customer.feedback.sdk.model.RequestData;
import com.oplus.gallery.business_lib.model.data.base.timeline.TimeNodeType;
import com.oplus.gallery.business_lib.timeline.viewmodel.a;
import com.oplus.gallery.business_lib.timeline.viewmodel.f;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import com.oplus.gallery.framework.abilities.data.model.a;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* compiled from: PickedMonthSlidingWindow.kt */
/* loaded from: classes10.dex */
public final class g6h extends f {
    public final String E;
    public final boolean F = true;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g6h(x8j x8j, tem tem, boolean z) {
        super(x8j, tem, z);
        Intrinsics.checkNotNullParameter(x8j, "swConfig");
        Intrinsics.checkNotNullParameter(tem, "onModelGetter");
        this.E = "TIMELINE.PickedMonthSlidingWindow#" + x8j.f12011a;
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.f, com.oplus.gallery.business_lib.timeline.viewmodel.a
    public final void D() {
        super.D();
        P(CollectionsKt.listOf("PICKED_YEAR"), false);
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.a
    public final void E(a<qlc> aVar) {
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
            TimeNodeType timeNodeType = TimeNodeType.MONTH;
            com.oplus.gallery.business_lib.timeline.viewmodel.a.z.getClass();
            extraMap.put("slotTitle", a.C0684a.a(q, timeNodeType));
            extraMap.put("slotSubTitle", a.C0684a.a(qlc.q(), TimeNodeType.DAY));
        }
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.a
    public final a.e f(int i, qlc qlc) {
        gam m;
        Intrinsics.checkNotNullParameter(qlc, MapController.ITEM_LAYER_TAG);
        x8j x8j = this.f13679a;
        if (x8j.c == 2) {
            ExtraMap extraMap = x8j.v;
            if (ExtraMap.getInt$default(extraMap, "nodeFullWidth", 0, 2, null) > 0 && (m = t().m(i)) != null) {
                IntRange intRange = m.e;
                if (i == intRange.getLast() && (i - intRange.getFirst()) % x8j.c == 0) {
                    return new a.e(this, i, qlc, ExtraMap.getInt$default(extraMap, "nodeFullWidth", 0, 2, null), x8j.g);
                }
            }
        }
        return new a.e(this, i, qlc, x8j.f, x8j.g);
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
