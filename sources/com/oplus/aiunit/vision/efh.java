package com.oplus.aiunit.vision;

import android.database.SQLException;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PoiCacheService.kt */
/* loaded from: classes8.dex */
public final class efh {

    /* renamed from: a  reason: collision with root package name */
    public static final efh f3663a = new efh();
    public static final ggh b;

    static {
        ggh b2 = ggh.b();
        Intrinsics.checkNotNullExpressionValue(b2, "getInstance(...)");
        b = b2;
    }

    public static void a(int i, List list) {
        Intrinsics.checkNotNullParameter(list, "resolvedPoiGridInfos");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            igh igh = (igh) it.next();
            igh.c.forEach(new Consumer(igh.f5487a, i) { // from class: com.oplus.aiunit.vision.yeh

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ long f12527a;
                public final /* synthetic */ int b;

                {
                    this.f12527a = r1;
                    this.b = r3;
                }

                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    long j = this.f12527a;
                    int i2 = this.b;
                    int intValue = ((Integer) obj).intValue();
                    try {
                        efh.b.getClass();
                        ggh.c(intValue, i2, j);
                    } catch (SQLException e) {
                        kg8.m("PoiCacheService", 3, e, dfh.INSTANCE);
                    }
                }
            });
        }
    }
}
