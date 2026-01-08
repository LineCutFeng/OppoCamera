package com.oplus.aiunit.vision;

import com.customer.feedback.sdk.model.RequestData;
import com.oplus.gallery.business_lib.model.data.base.timeline.PickedDayAlbum;
import com.oplus.gallery.business_lib.model.data.base.timeline.TimeNodeType;
import com.oplus.gallery.business_lib.timeline.viewmodel.c;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.LongRange;

/* compiled from: PickedDayReloadTask.kt */
/* loaded from: classes10.dex */
public abstract class n5h extends c {
    public final String A;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n5h(String str, ybm ybm, afi afi, e5h e5h, cdm cdm, boolean z) {
        super(str, ybm, afi, e5h, cdm, z);
        Intrinsics.checkNotNullParameter(str, "type");
        Intrinsics.checkNotNullParameter(ybm, "timelineInfo");
        Intrinsics.checkNotNullParameter(afi, "rangeInfo");
        Intrinsics.checkNotNullParameter(e5h, RequestData.TYPE_MODEL);
        Intrinsics.checkNotNullParameter(cdm, "reloadInfo");
        this.A = "TIMELINE.PickedDayReloadTask#".concat(str);
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.c, com.oplus.gallery.business_lib.timeline.viewmodel.g
    public final String p() {
        return this.A;
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.g
    public final Pair<IntRange, List<qlc>> q(int i, int i2) {
        PickedDayAlbum pickedDayAlbum;
        List<qlc> list;
        int i3 = (i + i2) - 1;
        ybm ybm = this.k;
        gam m = ybm.m(i);
        gam m2 = ybm.m(i3);
        String str = this.A;
        ux1 ux1 = this.m;
        if (!(m == null || m2 == null)) {
            long currentTimeMillis = System.currentTimeMillis();
            int first = m.e.getFirst();
            int last = m2.e.getLast();
            IntRange intRange = new IntRange(first, last);
            cdm cdm = this.n;
            cdm.c = first;
            cdm.d = (last - first) + 1;
            if (ux1 instanceof e5h) {
                LongRange longRange = m.d;
                long first2 = longRange.getFirst();
                LongRange longRange2 = m2.d;
                long min = Math.min(first2, longRange2.getFirst());
                long max = Math.max(longRange.getLast(), longRange2.getLast());
                Intrinsics.checkNotNull(ux1, "null cannot be cast to non-null type com.oplus.gallery.framework.abilities.data.timeline.PickedDayModel");
                shc mediaSet = ((e5h) ux1).getMediaSet();
                if (mediaSet instanceof PickedDayAlbum) {
                    pickedDayAlbum = (PickedDayAlbum) mediaSet;
                } else {
                    pickedDayAlbum = null;
                }
                if (pickedDayAlbum != null) {
                    list = pickedDayAlbum.R0(min, max);
                } else {
                    list = CollectionsKt.emptyList();
                }
                if (rfm.f9454a) {
                    StringBuilder a2 = bl2.a("loadMediaItems, reloadRange from (", i, ".. ", i3, "), to (");
                    u61.b(a2, first, ".. ", last, "), reloadDate from ");
                    a2.append(min);
                    ogc.b(a2, " to ", max, ", loadedCount:");
                    a2.append(list.size());
                    a2.append(", cost:");
                    a2.append(System.currentTimeMillis() - currentTimeMillis);
                    a2.append("ms");
                    kg8.e(str, a2.toString(), null);
                }
                return new Pair<>(intRange, list);
            }
        }
        IntRange intRange2 = new IntRange(i, i3);
        List<qlc> items = ux1.getItems(i, i2);
        StringBuilder a3 = bl2.a("loadMediaItems, no TimeNode found, reloadRange (", i, ".. ", i3, "), loadedCount:");
        a3.append(items.size());
        kg8.l(str, 3, a3.toString(), null);
        return new Pair<>(intRange2, items);
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.c, com.oplus.gallery.business_lib.timeline.viewmodel.g
    public final boolean u() {
        int i;
        PickedDayAlbum pickedDayAlbum;
        int i2 = this.k.f12487a.c;
        if (i2 == 4) {
            i = 33;
        } else if (i2 != 6) {
            i = 25;
        } else {
            i = 37;
        }
        ux1 ux1 = this.m;
        Intrinsics.checkNotNull(ux1, "null cannot be cast to non-null type com.oplus.gallery.framework.abilities.data.timeline.PickedDayModel");
        shc mediaSet = ((e5h) ux1).getMediaSet();
        if (mediaSet instanceof PickedDayAlbum) {
            pickedDayAlbum = (PickedDayAlbum) mediaSet;
        } else {
            pickedDayAlbum = null;
        }
        if (!(pickedDayAlbum == null || pickedDayAlbum.T == i)) {
            pickedDayAlbum.T = i;
            HashMap hashMap = pickedDayAlbum.q;
            Intrinsics.checkNotNullExpressionValue(hashMap, "mTimeNodesMap");
            synchronized (hashMap) {
                List list = (List) pickedDayAlbum.q.remove(TimeNodeType.PICKED_DAY);
            }
        }
        return super.u();
    }

    /* JADX WARNING: Removed duplicated region for block: B:30:0x008d  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x008f  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x009f A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:43:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.c
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean x(java.util.List<com.oplus.aiunit.vision.gam> r10, java.util.List<com.oplus.aiunit.vision.gam> r11) {
        /*
            r9 = this;
            java.lang.String r0 = "newTimeNodes"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "timeNodes"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            com.oplus.aiunit.vision.ybm r0 = r9.k
            java.util.concurrent.ConcurrentHashMap r1 = r0.m
            java.lang.String r2 = "totalCountContainSimilar"
            java.lang.Object r1 = r1.get(r2)
            java.lang.Integer r1 = (java.lang.Integer) r1
            r3 = -1
            if (r1 == 0) goto L_0x001e
            int r1 = r1.intValue()
            goto L_0x001f
        L_0x001e:
            r1 = r3
        L_0x001f:
            com.oplus.aiunit.vision.ux1 r4 = r9.m
            java.lang.String r5 = "null cannot be cast to non-null type com.oplus.gallery.framework.abilities.data.timeline.PickedDayModel"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r5)
            com.oplus.aiunit.vision.e5h r4 = (com.oplus.aiunit.vision.e5h) r4
            com.oplus.aiunit.vision.wmc r4 = r4.getMediaSet()
            boolean r5 = r4 instanceof com.oplus.gallery.business_lib.model.data.base.timeline.PickedDayAlbum
            r6 = 0
            if (r5 == 0) goto L_0x0034
            com.oplus.gallery.business_lib.model.data.base.timeline.PickedDayAlbum r4 = (com.oplus.gallery.business_lib.model.data.base.timeline.PickedDayAlbum) r4
            goto L_0x0035
        L_0x0034:
            r4 = r6
        L_0x0035:
            r5 = 0
            if (r4 == 0) goto L_0x008a
            int r7 = r4.R
            if (r7 != r3) goto L_0x0088
            com.oplus.aiunit.vision.gfi$a r3 = new com.oplus.aiunit.vision.gfi$a     // Catch: Exception -> 0x007d
            r3.<init>()     // Catch: Exception -> 0x007d
            r3.f6623a = r5     // Catch: Exception -> 0x007d
            r7 = 20
            r3.b = r7     // Catch: Exception -> 0x007d
            com.oplus.aiunit.vision.e93 r7 = new com.oplus.aiunit.vision.e93     // Catch: Exception -> 0x007d
            r7.<init>()     // Catch: Exception -> 0x007d
            r3.h = r7     // Catch: Exception -> 0x007d
            java.lang.String r7 = r4.T0()     // Catch: Exception -> 0x007d
            r3.f = r7     // Catch: Exception -> 0x007d
            r3.g = r6     // Catch: Exception -> 0x007d
            com.oplus.aiunit.vision.gfi r7 = new com.oplus.aiunit.vision.gfi     // Catch: Exception -> 0x007d
            r7.<init>(r3)     // Catch: Exception -> 0x007d
            java.lang.Object r3 = r7.a()     // Catch: Exception -> 0x007d
            java.io.Closeable r3 = (java.io.Closeable) r3     // Catch: Exception -> 0x007d
            r7 = r3
            android.database.Cursor r7 = (android.database.Cursor) r7     // Catch: all -> 0x0075
            r7.moveToFirst()     // Catch: all -> 0x0075
            int r7 = r7.getInt(r5)     // Catch: all -> 0x0075
            kotlin.Unit r8 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0073
            kotlin.io.CloseableKt.closeFinally(r3, r6)     // Catch: Exception -> 0x0071
            goto L_0x0086
        L_0x0071:
            r3 = move-exception
            goto L_0x007f
        L_0x0073:
            r6 = move-exception
            goto L_0x0077
        L_0x0075:
            r6 = move-exception
            r7 = r5
        L_0x0077:
            throw r6     // Catch: all -> 0x0078
        L_0x0078:
            r8 = move-exception
            kotlin.io.CloseableKt.closeFinally(r3, r6)     // Catch: Exception -> 0x0071
            throw r8     // Catch: Exception -> 0x0071
        L_0x007d:
            r3 = move-exception
            r7 = r5
        L_0x007f:
            java.lang.String r6 = "PickedDayAlbum"
            com.oplus.aiunit.vision.u4h r8 = com.oplus.aiunit.vision.u4h.INSTANCE
            com.oplus.aiunit.vision.kg8.q(r6, r3, r8)
        L_0x0086:
            r4.R = r7
        L_0x0088:
            int r3 = r4.R
        L_0x008a:
            r4 = 1
            if (r1 == r3) goto L_0x008f
            r1 = r4
            goto L_0x0090
        L_0x008f:
            r1 = r5
        L_0x0090:
            java.util.concurrent.ConcurrentHashMap r0 = r0.m
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r0.put(r2, r3)
            boolean r9 = super.x(r10, r11)
            if (r9 == 0) goto L_0x00a2
            if (r1 != 0) goto L_0x00a2
            r5 = r4
        L_0x00a2:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.n5h.x(java.util.List, java.util.List):boolean");
    }
}
