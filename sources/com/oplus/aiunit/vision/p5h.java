package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.baidu.platform.comapi.map.MapController;
import com.customer.feedback.sdk.model.RequestData;
import com.oplus.gallery.business_lib.model.data.base.timeline.PickedDayAlbum;
import com.oplus.gallery.business_lib.seniorpicked.layout.data.Grid;
import com.oplus.gallery.business_lib.seniorpicked.layout.data.PickedDayTypesettingConfig;
import com.oplus.gallery.business_lib.timeline.viewmodel.a;
import com.oplus.gallery.business_lib.timeline.viewmodel.f;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import com.oplus.gallery.framework.abilities.data.model.a;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* compiled from: PickedDaySlidingWindow.kt */
@SourceDebugExtension({"SMAP\nPickedDaySlidingWindow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PickedDaySlidingWindow.kt\ncom/oplus/gallery/timelinepage/slidingwindow/PickedDaySlidingWindow\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,167:1\n1#2:168\n*E\n"})
/* loaded from: classes10.dex */
public final class p5h extends f {
    public final String E;
    public final boolean F = true;
    public PickedDayTypesettingConfig G;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p5h(x8j x8j, sem sem, boolean z) {
        super(x8j, sem, z);
        Intrinsics.checkNotNullParameter(x8j, "swConfig");
        Intrinsics.checkNotNullParameter(sem, "onModelGetter");
        this.E = "TIMELINE.PickedDaySlidingWindow#" + x8j.f12011a;
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.a
    public final void C() {
        super.C();
        i();
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.f, com.oplus.gallery.business_lib.timeline.viewmodel.a
    public final void D() {
        super.D();
        P(CollectionsKt.listOf((Object[]) new String[]{"DAY_MORE_COL", "DAY", "DAY_LESS_COL"}), true);
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.a
    public final void E(a<qlc> aVar) {
        Intrinsics.checkNotNullParameter(aVar, RequestData.TYPE_MODEL);
        Intrinsics.checkNotNullParameter(aVar, RequestData.TYPE_MODEL);
        aVar.setPositiveOrder(w());
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.a
    public final void F(boolean z) {
        i();
        super.F(z);
        p().setPositiveOrder(z);
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.a
    public final void H(int i, qlc qlc, vam vam) {
        Intrinsics.checkNotNullParameter(vam, "viewData");
        Intrinsics.checkNotNullParameter(qlc, MapController.ITEM_LAYER_TAG);
        vam u = u(i);
        if (u != null) {
            a.e f = f(i, qlc);
            a.e eVar = u.e;
            if (eVar != null) {
                boolean z = true;
                if (eVar.f9270a != 1) {
                    z = false;
                }
                if ((z || eVar.g()) && f.f == eVar.f && f.g == eVar.g) {
                    return;
                }
            }
            this.s.a(u.getPosition(), f);
            u.e = f;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0042, code lost:
        if (r2 == true) goto L_0x0046;
     */
    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.a
    @androidx.annotation.VisibleForTesting(otherwise = 4)
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void N(com.oplus.gallery.foundation.util.collections.ExtraMap r3, com.oplus.aiunit.vision.qlc r4) {
        /*
            r2 = this;
            java.lang.String r0 = "map"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            if (r4 != 0) goto L_0x0008
            return
        L_0x0008:
            int r0 = r4.t()
            long r0 = (long) r0
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.String r1 = "videoDurationSeconds"
            r3.put(r1, r0)
            int r0 = r4.G()
            r1 = 3
            if (r0 != r1) goto L_0x002a
            java.lang.String[] r0 = com.oplus.aiunit.vision.exk.f3887a
            int r0 = r4.t()
            long r0 = (long) r0
            java.lang.String r0 = com.oplus.aiunit.vision.exk.c(r0)
            goto L_0x002c
        L_0x002a:
            java.lang.String r0 = ""
        L_0x002c:
            java.lang.String r1 = "videoDurationText"
            r3.put(r1, r0)
            com.oplus.aiunit.vision.sla<com.oplus.aiunit.vision.fue> r2 = r2.i
            if (r2 == 0) goto L_0x0045
            com.oplus.aiunit.vision.fue r0 = r4.b
            java.lang.String r1 = "getPath(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            boolean r2 = r2.i(r0)
            r0 = 1
            if (r2 != r0) goto L_0x0045
            goto L_0x0046
        L_0x0045:
            r0 = 0
        L_0x0046:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)
            java.lang.String r0 = "isSelected"
            r3.put(r0, r2)
            long r0 = r4.x()
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            java.lang.String r0 = "fileSize"
            r3.put(r0, r2)
            long r0 = r4.p()
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            java.lang.String r0 = "dateModifiedInSec"
            r3.put(r0, r2)
            int r2 = r4.t()
            long r0 = (long) r2
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            java.lang.String r0 = "videoDurationInSec"
            r3.put(r0, r2)
            long r0 = r4.q()
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            java.lang.String r0 = "dateTakenInMs"
            r3.put(r0, r2)
            r2 = 2
            double[] r2 = new double[r2]
            r4.B(r2)
            java.lang.String r0 = "latLong"
            r3.put(r0, r2)
            int r2 = com.oplus.aiunit.vision.vlc.g(r4)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.String r0 = "thumbRotation"
            r3.put(r0, r2)
            java.lang.String r2 = r4.o()
            if (r2 == 0) goto L_0x00ab
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            java.lang.String r4 = "cropRectKey"
            r3.put(r4, r2)
        L_0x00ab:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.p5h.N(com.oplus.gallery.foundation.util.collections.ExtraMap, com.oplus.aiunit.vision.qlc):void");
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.f, com.oplus.gallery.business_lib.timeline.viewmodel.a
    public final boolean O() {
        boolean z;
        Bundle specifiedCount = p().getSpecifiedCount();
        if (this.k.getInt("key_image_count") == specifiedCount.getInt("key_image_count") && this.k.getInt("key_video_count") == specifiedCount.getInt("key_video_count")) {
            z = false;
        } else {
            z = true;
        }
        PickedDayAlbum.Count[] values = PickedDayAlbum.Count.values();
        for (PickedDayAlbum.Count count : values) {
            if (z || this.k.getInt(count.getKey()) != specifiedCount.getInt(count.getKey())) {
                z = true;
            } else {
                z = false;
            }
        }
        if (z) {
            Intrinsics.checkNotNullParameter(specifiedCount, "<set-?>");
            this.k = specifiedCount;
        }
        return z;
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.a
    public final a.e f(int i, qlc qlc) {
        Intrinsics.checkNotNullParameter(qlc, MapController.ITEM_LAYER_TAG);
        x8j x8j = this.f13679a;
        int i2 = x8j.f;
        gam m = t().m(i);
        int i3 = x8j.g;
        if (m != null) {
            IntRange intRange = m.e;
            int first = i - intRange.getFirst();
            Grid grid = null;
            if (this.G == null) {
                this.G = t5h.b.getValue().b(ExtraMap.getFloat$default(x8j.v, "screenRatio", 0.0f, 2, null), x8j.c);
            }
            PickedDayTypesettingConfig pickedDayTypesettingConfig = this.G;
            if (pickedDayTypesettingConfig != null) {
                grid = pickedDayTypesettingConfig.getGrid(first, CollectionsKt.count(intRange));
            }
            if (grid != null) {
                i2 = (int) (grid.getWidth() * ((float) x8j.f));
                i3 = (int) (grid.getHeight() * ((float) i3));
            }
        }
        return new a.e(this, i, qlc, i2, i3);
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
