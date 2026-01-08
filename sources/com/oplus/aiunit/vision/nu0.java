package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.WorkerThread;
import com.oplus.aiunit.vision.md7;
import com.oplus.aiunit.vision.yjj;
import com.oplus.andes.photos.kit.search.common.DataObserver$Operation;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AndesPhotosKit.java */
/* loaded from: classes7.dex */
public final class nu0 {
    public static final nu0 e = a.f7771a;

    /* renamed from: a  reason: collision with root package name */
    public final ej8 f7770a = ej8.c;
    public final dv0 b = new dv0();
    public final AtomicBoolean c = new AtomicBoolean(false);
    public final md7 d = md7.a.f7140a;

    /* compiled from: AndesPhotosKit.java */
    /* loaded from: classes7.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final nu0 f7771a = new nu0();
    }

    @WorkerThread
    public final synchronized void a(Context context) {
        if (!this.c.get()) {
            b(context);
            this.c.set(true);
            yzb.g("AndesPhotosKit", "[init] success. KitVersion:2.3.9");
        } else {
            yzb.h("AndesPhotosKit", "[init] repeated init.");
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:138:0x04e3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(android.content.Context r20) {
        /*
        // Method dump skipped, instructions count: 1371
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.nu0.b(android.content.Context):void");
    }

    public final boolean c() {
        return this.c.get();
    }

    public final void d(o35 o35, DataObserver$Operation dataObserver$Operation, List list) {
        pjc pjc;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        if (!list.isEmpty() && (pjc = this.f7770a.b) != null) {
            y0b y0b = pjc.f8529a;
            y0b.getClass();
            String str = "[syncMediaData] start syncMediaData, operation: " + dataObserver$Operation + ", mediaDataEntries.size: " + list.size();
            yzb.a("IndexSyncDataQueue", str);
            Lazy<yjj> lazy = yjj.b;
            yjj.b.a().b(snl.c, c9l.c, q8l.c, -1, str);
            List<String> list2 = st0.f10066a;
            List<wt0> list3 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
            for (wt0 wt0 : list3) {
                Intrinsics.checkNotNullParameter(wt0, "bo");
                int i7 = wt0.f11845a;
                int i8 = wt0.b;
                Integer num = wt0.c;
                if (num != null) {
                    i = num.intValue();
                } else {
                    i = -1;
                }
                String str2 = wt0.d;
                String str3 = wt0.e;
                String str4 = wt0.f;
                String str5 = wt0.g;
                String str6 = wt0.h;
                String str7 = wt0.i;
                Long l = wt0.j;
                List<String> list4 = wt0.k;
                String str8 = wt0.l;
                String str9 = wt0.m;
                List<String> list5 = wt0.n;
                List<String> list6 = wt0.o;
                Long l2 = wt0.p;
                String str10 = wt0.q;
                String str11 = wt0.r;
                String str12 = wt0.s;
                String str13 = wt0.t;
                String str14 = wt0.u;
                String str15 = wt0.v;
                List<String> list7 = wt0.w;
                List<String> list8 = wt0.x;
                List<String> list9 = wt0.y;
                List<String> list10 = wt0.z;
                List<String> list11 = wt0.A;
                Integer num2 = wt0.B;
                if (num2 != null) {
                    i2 = num2.intValue();
                } else {
                    i2 = -1;
                }
                Integer num3 = wt0.C;
                if (num3 != null) {
                    i3 = num3.intValue();
                } else {
                    i3 = -1;
                }
                Integer num4 = wt0.D;
                if (num4 != null) {
                    i4 = num4.intValue();
                } else {
                    i4 = -1;
                }
                Integer num5 = wt0.E;
                if (num5 != null) {
                    i5 = num5.intValue();
                } else {
                    i5 = -1;
                }
                Integer num6 = wt0.F;
                if (num6 != null) {
                    i6 = num6.intValue();
                } else {
                    i6 = -1;
                }
                arrayList.add(new gjc(null, i7, i8, i, str2, str3, str4, str5, str6, str7, l, list4, str8, str9, list5, list6, l2, str10, str11, str12, str13, str14, str15, list7, list8, list9, list10, list11, i2, i3, i4, i5, i6, wt0.G, wt0.H, 0, 0));
            }
            y0b.f12343a.offer(new pde(dataObserver$Operation, arrayList, new ArrayList(), 0, 0, o35));
            if (y0b.d.getAndSet(true)) {
                yzb.a("IndexSyncDataQueue", "[handleSyncTask] syncDataTask is running");
            } else {
                md7.a.f7140a.b.submit(new am2(y0b, 2));
            }
        }
    }
}
