package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import com.oplus.aiunit.vision.gfi;
import com.oplus.gallery.business_lib.model.data.base.timeline.TimeNodeType;
import com.oplus.gallery.business_lib.seniorpicked.PageState;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.LongRange;
import kotlin.ranges.RangesKt;

/* compiled from: PickedYearMonthAlbum.kt */
@SourceDebugExtension({"SMAP\nPickedYearMonthAlbum.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PickedYearMonthAlbum.kt\ncom/oplus/gallery/business_lib/model/data/base/timeline/PickedYearMonthAlbum\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Cursor.kt\nandroidx/core/database/CursorKt\n*L\n1#1,363:1\n1#2:364\n60#3:365\n60#3:366\n*S KotlinDebug\n*F\n+ 1 PickedYearMonthAlbum.kt\ncom/oplus/gallery/business_lib/model/data/base/timeline/PickedYearMonthAlbum\n*L\n263#1:365\n275#1:366\n*E\n"})
/* loaded from: classes8.dex */
public final class u6h extends bt1 {
    public final ArrayList R = new ArrayList();

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u6h(Context context, fue fue) {
        super(context, fue);
        Intrinsics.checkNotNullParameter(fue, "path");
        Intrinsics.checkNotNullParameter(context, "application");
        Intrinsics.checkNotNullParameter("month ASC, senior_score DESC, datetaken DESC, media_id DESC", "<set-?>");
        this.O = "month ASC, senior_score DESC, datetaken DESC, media_id DESC";
        Intrinsics.checkNotNullParameter("month DESC, senior_score DESC, datetaken DESC, media_id DESC", "<set-?>");
        this.P = "month DESC, senior_score DESC, datetaken DESC, media_id DESC";
    }

    public static void Q0(Cursor cursor, int i, ArrayList arrayList) {
        boolean z;
        Float f;
        float f2;
        long j;
        Float f3;
        float f4;
        int i2 = 0;
        String string = cursor.getString(0);
        int i3 = 1;
        if (string == null || string.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            cursor.moveToNext();
            if (!cursor.isAfterLast()) {
                Q0(cursor, i, arrayList);
            }
            kg8.c("PickedYearMonthAlbum", 3, new r6h(cursor));
            return;
        }
        long j2 = cursor.getLong(1);
        if (cursor.isNull(2)) {
            f = null;
        } else {
            f = Float.valueOf(cursor.getFloat(2));
        }
        if (f != null) {
            f2 = f.floatValue();
        } else {
            f2 = -1.0f;
        }
        int i4 = i;
        int i5 = 1;
        long j3 = j2;
        while (true) {
            if (!cursor.moveToNext()) {
                j = j3;
                break;
            }
            String string2 = cursor.getString(i2);
            long j4 = cursor.getLong(i3);
            if (cursor.isNull(2)) {
                f3 = null;
            } else {
                f3 = Float.valueOf(cursor.getFloat(2));
            }
            if (f3 != null) {
                f4 = f3.floatValue();
            } else {
                f4 = -1.0f;
            }
            if (!Intrinsics.areEqual(string2, string)) {
                j = j3;
                break;
            }
            i5++;
            long coerceAtMost = RangesKt.coerceAtMost(j4, j3);
            j2 = RangesKt.coerceAtLeast(j4, j2);
            if (f4 > f2) {
                i4 = (i + i5) - 1;
                f2 = f4;
            }
            j3 = coerceAtMost;
            i2 = 0;
            i3 = 1;
        }
        Intrinsics.checkNotNull(string);
        int i6 = i5 + i;
        gam gam = new gam(string, arrayList.size(), uam.g(j), new LongRange(j, j2), new IntRange(i, i6 - 1), IntRange.Companion.getEMPTY(), null, null, null);
        gam.d(i4);
        gam.m = i4;
        arrayList.add(gam);
        if (!cursor.isAfterLast()) {
            Q0(cursor, i6, arrayList);
        }
    }

    @Override // com.oplus.aiunit.vision.shc
    public final Cursor A0(TimeNodeType timeNodeType) {
        Intrinsics.checkNotNullParameter(timeNodeType, "type");
        gfi.a aVar = new gfi.a();
        aVar.f6623a = 0;
        aVar.b = 20;
        aVar.h = new e93();
        aVar.f = " SELECT year,datetaken,senior_score FROM (" + ((CharSequence) R0()) + ")";
        return (Cursor) aVar.a().a();
    }

    @Override // com.oplus.aiunit.vision.shc
    public final void F0() {
        Throwable th;
        TimeNodeType timeNodeType = TimeNodeType.PICKED_YEAR;
        Object obj = null;
        try {
            long currentTimeMillis = System.currentTimeMillis();
            Cursor A0 = A0(timeNodeType);
            try {
                kg8 kg8 = kg8.f6299a;
                long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                ArrayList arrayList = new ArrayList();
                if (A0 != null && A0.moveToNext()) {
                    Q0(A0, 0, arrayList);
                    HashMap hashMap = this.q;
                    Intrinsics.checkNotNullExpressionValue(hashMap, "mTimeNodesMap");
                    synchronized (hashMap) {
                        List list = (List) this.q.put(timeNodeType, arrayList);
                    }
                }
                StringBuilder sb = new StringBuilder("updateTimeNodes type:");
                sb.append(timeNodeType);
                sb.append(", getCount:");
                if (A0 != null) {
                    obj = Integer.valueOf(A0.getCount());
                }
                sb.append(obj);
                sb.append(", nodes.size:");
                sb.append(arrayList.size());
                sb.append(", queryTime:");
                sb.append(currentTimeMillis2);
                sb.append("ms, totalTime:");
                sb.append(System.currentTimeMillis() - currentTimeMillis);
                sb.append("ms");
                kg8.b("PickedYearMonthAlbum", 3, sb.toString());
                yfa.a(A0);
            } catch (Throwable th2) {
                th = th2;
                obj = A0;
                yfa.a((Closeable) obj);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // com.oplus.aiunit.vision.abm, com.oplus.aiunit.vision.wmc
    public final List<qlc> M(int i, int i2) {
        if (i <= -1 || i2 <= 0) {
            kg8.l("PickedYearMonthAlbum", 3, cfi.a("getSubMediaItem invalid start:", i, " or count:", i2), null);
            return new ArrayList();
        }
        synchronized (this.R) {
            long currentTimeMillis = System.currentTimeMillis();
            ArrayList arrayList = this.R;
            if (!arrayList.isEmpty()) {
                arrayList = null;
            }
            if (arrayList != null) {
                StringBuilder R0 = R0();
                gfi.a aVar = new gfi.a();
                boolean z = false;
                aVar.f6623a = 0;
                aVar.b = 20;
                aVar.h = new d5h();
                aVar.f = R0.toString();
                List list = (List) new gfi(aVar).a();
                List list2 = list;
                if (list2 == null || list2.isEmpty()) {
                    z = true;
                }
                if (!z) {
                    ArrayList arrayList2 = this.R;
                    Intrinsics.checkNotNull(list);
                    arrayList2.addAll(list);
                }
            }
            StringBuilder sb = new StringBuilder("getSubMediaItem -> Start index:");
            sb.append(i);
            sb.append(", count:");
            sb.append(i2);
            sb.append(", size: ");
            sb.append(this.R.size());
            sb.append(", cost: ");
            kg8 kg8 = kg8.f6299a;
            sb.append(System.currentTimeMillis() - currentTimeMillis);
            kg8.b("PickedYearMonthAlbum", 3, sb.toString());
            if (i >= this.R.size()) {
                kg8.l("PickedYearMonthAlbum", 3, "getSubMediaItem sub list index out of size.", null);
                return new ArrayList();
            }
            ArrayList arrayList3 = this.R;
            return CollectionsKt.toMutableList((Collection) arrayList3.subList(i, RangesKt.coerceAtMost(i2 + i, arrayList3.size())));
        }
    }

    @Override // com.oplus.aiunit.vision.abm, com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "PickedYearMonthAlbum";
    }

    public final StringBuilder R0() {
        String str;
        StringBuilder a2 = wdo.a(" SELECT  *  FROM ( SELECT ");
        a2.append((CharSequence) m65.P("local_media", qwb.l0));
        a2.append(",");
        a2.append((CharSequence) m65.P(null, a5h.y0));
        a2.append((CharSequence) getClass());
        a2.append(" ORDER BY " + this.h);
        a2.append(") GROUP BY month ORDER BY month");
        if (r0()) {
            str = " ASC ";
        } else {
            str = " DESC ";
        }
        a2.append(str);
        return a2;
    }

    @Override // com.oplus.aiunit.vision.abm, com.oplus.aiunit.vision.shc
    public final void w0() {
        super.w0();
        synchronized (this.R) {
            this.R.clear();
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.oplus.aiunit.vision.bt1, com.oplus.aiunit.vision.abm, com.oplus.aiunit.vision.shc
    public final void x0() {
        kg8.b("PickedYearMonthAlbum", 3, "onReload");
        super.x0();
        long currentTimeMillis = System.currentTimeMillis();
        PageState pageState = PageState.STATE_PICKED_MEDIA;
        List O0 = bt1.O0(J0(pageState), pageState);
        if (O0.size() < 2 || ((List) O0.get(0)).size() < 2 || ((List) O0.get(1)).size() < 2) {
            kg8.s("PickedYearMonthAlbum", 3, null, s6h.INSTANCE, 4);
            bt1.P0(0, 0);
            return;
        }
        int intValue = ((Number) ((List) O0.get(0)).get(1)).intValue() + ((Number) ((List) O0.get(0)).get(0)).intValue();
        int intValue2 = ((Number) ((List) O0.get(1)).get(1)).intValue() + ((Number) ((List) O0.get(1)).get(0)).intValue();
        int i = intValue + intValue2;
        bt1.P0(i, intValue);
        kg8.c("PickedYearMonthAlbum", 3, new t6h(i, intValue, intValue2, O0, currentTimeMillis));
    }
}
