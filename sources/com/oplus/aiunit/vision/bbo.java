package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.yd1;
import com.oplus.cardwidget.util.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class bbo<T extends yd1> {

    /* renamed from: a  reason: collision with root package name */
    public static final b f2299a = new b();
    public static final a b = new a();

    /* loaded from: classes7.dex */
    public static final class a extends ThreadLocal<Boolean> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.lang.ThreadLocal
        public final Boolean initialValue() {
            return Boolean.FALSE;
        }
    }

    /* loaded from: classes7.dex */
    public static final class b extends ThreadLocal<List<xbo<yd1>>> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.lang.ThreadLocal
        public final List<xbo<yd1>> initialValue() {
            return new ArrayList();
        }
    }

    public static void a(yd1 yd1) {
        Intrinsics.checkNotNullParameter(yd1, NotificationCompat.CATEGORY_EVENT);
        a aVar = b;
        Boolean bool = aVar.get();
        Intrinsics.checkNotNullExpressionValue(bool, "isPublishing.get()");
        if (bool.booleanValue()) {
            Logger.INSTANCE.d("EventPublisher", "is publishing, not publish again");
            return;
        }
        try {
            aVar.set(Boolean.TRUE);
            List<xbo<yd1>> list = f2299a.get();
            Logger.INSTANCE.d("EventPublisher", Intrinsics.stringPlus("event is publishing...", list));
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    ((xbo) it.next()).a(yd1);
                }
            }
        } finally {
            aVar.set(Boolean.FALSE);
        }
    }

    public static void b(xbo xbo) {
        Intrinsics.checkNotNullParameter(xbo, "subscriber");
        if (!b.get().booleanValue()) {
            Logger.INSTANCE.d("EventPublisher", "subscribe...");
            f2299a.get().add(xbo);
            return;
        }
        Logger.INSTANCE.d("EventPublisher", "is publishing, not allow subscribe");
    }
}
