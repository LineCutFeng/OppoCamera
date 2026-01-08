package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.timeline.view.TimelineView;
import com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel;
import com.oplus.gallery.business_lib.timeline.viewmodel.a;
import com.oplus.gallery.timelinepage.slotcarouse.SourceType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: CarouselMode.kt */
@SourceDebugExtension({"SMAP\nCarouselMode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CarouselMode.kt\ncom/oplus/gallery/timelinepage/slotcarouse/mode/CarouselMode\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,128:1\n1603#2,9:129\n1855#2:138\n1856#2:140\n1612#2:141\n1#3:139\n*S KotlinDebug\n*F\n+ 1 CarouselMode.kt\ncom/oplus/gallery/timelinepage/slotcarouse/mode/CarouselMode\n*L\n79#1:129,9\n79#1:138\n79#1:140\n79#1:141\n79#1:139\n*E\n"})
/* loaded from: classes10.dex */
public abstract class f73 {

    /* renamed from: a  reason: collision with root package name */
    public final TimelineView f4017a;
    public final TimelineViewModel b;
    public final String c = "CarouselModel.".concat(getClass().getSimpleName());
    public final boolean d = bq4.e("is_support_dolby_decode", false, 6);
    public final ArrayList e;

    public f73(TimelineView timelineView, TimelineViewModel timelineViewModel) {
        Intrinsics.checkNotNullParameter(timelineView, "timelineView");
        Intrinsics.checkNotNullParameter(timelineViewModel, "timelineViewModel");
        this.f4017a = timelineView;
        this.b = timelineViewModel;
        ArrayList arrayList = new ArrayList();
        arrayList.add(SourceType.VIDEO);
        this.e = arrayList;
    }

    public List<g73> a(List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ArrayList arrayList = new ArrayList();
        for (Number number : list) {
            g73 b = b(number.intValue(), false, true);
            if (b != null) {
                arrayList.add(b);
            }
        }
        return arrayList;
    }

    public final g73 b(int i, boolean z, boolean z2) {
        a.e eVar;
        qlc N;
        Pair pair;
        int i2;
        long j;
        TimelineView timelineView = this.f4017a;
        vam p = timelineView.n.d.p(i);
        if (p == null || (eVar = p.e) == null || (N = this.b.N(i, timelineView.l())) == null) {
            return null;
        }
        int s = N.s();
        if (!(N instanceof lxb)) {
            ArrayList d = d();
            SourceType sourceType = SourceType.IMAGE;
            if (!d.contains(sourceType)) {
                return null;
            }
            pair = new Pair(sourceType, 2000L);
        } else if (!t0d.g(((lxb) N).F) || this.d) {
            pair = new Pair(SourceType.VIDEO, Integer.valueOf(e(s)));
        } else {
            ArrayList d2 = d();
            SourceType sourceType2 = SourceType.IMAGE;
            if (!d2.contains(sourceType2)) {
                return null;
            }
            pair = new Pair(sourceType2, 2000L);
        }
        if (pair.getFirst() == SourceType.VIDEO) {
            i2 = 0;
        } else {
            i2 = N.K();
        }
        int c = c(i);
        SourceType sourceType3 = (SourceType) pair.getFirst();
        if (z2) {
            j = ((Number) pair.getSecond()).longValue();
        } else {
            j = 0;
        }
        return new g73(i, c, eVar, i2, sourceType3, N, j, z);
    }

    public ArrayList d() {
        return this.e;
    }

    public int e(int i) {
        return RangesKt.coerceAtMost(i, 3000);
    }

    public int c(int i) {
        return i;
    }

    public void f(int i, int i2) {
    }
}
